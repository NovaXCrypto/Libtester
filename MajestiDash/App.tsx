import React,{useEffect,useState} from 'react';
import {SafeAreaView,StatusBar,StyleSheet,Text,TouchableOpacity,View,ScrollView} from 'react-native';
import {CompletionState,requestInterstitialAd,setUserConsent,showInterstitialAd} from '@react-native-tapsell-mediation/tapsell';

const ZONE_ID='690baa8bc424f72658802e1e';

export default function App(){
 const [status,setStatus]=useState('برای شروع، درخواست تبلیغ را بزنید.');
 const [adId,setAdId]=useState<string|null>(null);
 const [busy,setBusy]=useState(false);
 const [logs,setLogs]=useState<string[]>([]);
 const addLog=(value:string)=>{console.log('[MajestiDash]',value);setLogs(old=>[value,...old].slice(0,12));};
 useEffect(()=>{try{setUserConsent(true);setStatus('SDK آماده است؛ می‌توانید تبلیغ درخواست کنید.');addLog('User consent configured');}catch(e){setStatus('خطا در تنظیم رضایت کاربر');addLog(String(e));}},[]);
 const requestAd=async()=>{if(busy)return;setBusy(true);setAdId(null);setStatus('در حال ارسال درخواست تبلیغ...');addLog('requestInterstitialAd');try{const id=await requestInterstitialAd(ZONE_ID);setAdId(id);setStatus('تبلیغ با موفقیت دریافت شد.');addLog('onSuccess: '+id);}catch(e){setStatus('درخواست تبلیغ ناموفق بود.');addLog('onError: '+String(e));}finally{setBusy(false);}};
 const showAd=()=>{if(!adId)return;const id=adId;setAdId(null);setStatus('در حال نمایش تبلیغ...');addLog('showInterstitialAd');showInterstitialAd(id,{onAdImpression:()=>{setStatus('تبلیغ نمایش داده شد.');addLog('onAdImpression');},onAdClicked:()=>addLog('onAdClicked'),onAdClosed:(state:CompletionState)=>{setStatus(state===CompletionState.COMPLETED?'نمایش تبلیغ کامل شد.':'تبلیغ بسته شد.');addLog('onAdClosed: '+CompletionState[state]);},onAdFailed:(error:string)=>{setStatus('نمایش تبلیغ ناموفق بود.');addLog('onAdFailed: '+error);}});};
 return <SafeAreaView style={styles.safe}><StatusBar barStyle="light-content" backgroundColor="#0A0F1E"/><ScrollView contentContainerStyle={styles.container}>
  <View style={styles.logo}><Text style={styles.logoText}>M</Text></View><Text style={styles.brand}>MAJESTI DASH</Text><Text style={styles.title}>تبلیغ، با یک لمس</Text><Text style={styles.subtitle}>React Native · Tapsell Interstitial</Text>
  <View style={styles.card}><Text style={styles.tag}>TAPSELL MEDIATION</Text><Text style={styles.status}>{status}</Text>
   <TouchableOpacity style={[styles.button,busy&&styles.disabled]} disabled={busy} onPress={requestAd}><Text style={styles.buttonText}>{busy?'در حال بارگذاری...':'درخواست تبلیغ'}</Text></TouchableOpacity>
   <TouchableOpacity style={[styles.button,styles.secondary,!adId&&styles.disabled]} disabled={!adId} onPress={showAd}><Text style={styles.buttonText}>نمایش تبلیغ</Text></TouchableOpacity>
  </View>
  <View style={styles.logs}><Text style={styles.logTitle}>گزارش رویدادها</Text>{logs.length?logs.map((line,i)=><Text key={i} style={styles.log}>{line}</Text>):<Text style={styles.log}>هنوز رویدادی ثبت نشده است.</Text>}</View>
  <Text style={styles.footer}>MAJESTI DASH  |  ANDROID</Text>
 </ScrollView></SafeAreaView>;
}

const styles=StyleSheet.create({safe:{flex:1,backgroundColor:'#0A0F1E'},container:{flexGrow:1,justifyContent:'center',padding:24},logo:{width:72,height:72,borderRadius:22,backgroundColor:'#7657F6',alignSelf:'center',alignItems:'center',justifyContent:'center',marginBottom:20},logoText:{fontSize:34,fontWeight:'800',color:'#fff'},brand:{textAlign:'center',color:'#B9B8FF',fontSize:14,fontWeight:'800',letterSpacing:2},title:{textAlign:'center',color:'#fff',fontSize:28,fontWeight:'800',marginTop:16},subtitle:{textAlign:'center',color:'#9BA8C5',fontSize:14,marginTop:8},card:{backgroundColor:'#151E35',borderColor:'#283654',borderWidth:1,borderRadius:24,padding:22,marginTop:34},tag:{textAlign:'center',color:'#9DABCD',fontWeight:'700',fontSize:12,letterSpacing:1},status:{color:'#E2E7F5',fontSize:15,textAlign:'center',lineHeight:24,marginVertical:24},button:{height:56,borderRadius:15,backgroundColor:'#7657F6',alignItems:'center',justifyContent:'center',marginTop:10},secondary:{backgroundColor:'#35415E'},disabled:{opacity:.45},buttonText:{color:'#fff',fontSize:16,fontWeight:'800'},logs:{marginTop:24,padding:16,borderRadius:16,backgroundColor:'#111A2D'},logTitle:{color:'#B9B8FF',fontSize:13,fontWeight:'800',marginBottom:8},log:{color:'#AAB6CF',fontSize:11,lineHeight:19},footer:{textAlign:'center',color:'#667493',fontSize:10,marginTop:25,letterSpacing:1}});
