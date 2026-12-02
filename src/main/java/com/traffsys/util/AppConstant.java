package com.traffsys.util;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import lombok.experimental.UtilityClass;

@UtilityClass
public class AppConstant {


	public final int FAIL_STATUS_CODE = 0;



	public final String FAILED = "Fail";
	public final String NO_CONTENT = "No record";
	public final String ID_REQUIRED = "Id Required";
	public final String INTERNAL_SERVER_ERROR = "Internal server error";
	public final String BAD_REQUEST = "bad request";
	public final String RESOURCE_NOT_FOUND = "Resource not found";
	public final String REDIS_ERROR = "Redis error";
	public final String BAD_CREDENTIALS = "Bad credential";
	public final String ACCOUNT_DISABLED = "Account disabled";
	public final String ACCOUNT_LOCKED = "Account locked";
	public final Object EVIDENCE_NOT_PRESENT = "Evidence not found";
	public final String OUT_OF_MEMORY = "Out of memory";

    public static final String androidFcmKey = "key=AAAA1uzfpPI:APA91bEpJxbQ17LslnDOgIqVdRIK53JuaMFIEKkUqYGB8Omb61XTCxZdV1G5F05EgjP21zr0Wg15bhiKhHbIesXlvVc3y5_uQZxHouOlqZXZPMYzvjDiZJs5iVmoqAu5ySG8WeU6z9CM";

    // URL to send notification for FCM
    public static final String androidFcmUrl = "http://fcm.googleapis.com/fcm/send";

    public static final Boolean is_background = false;

    public static final boolean RAJASTHAN_CLIENT = false;
    public static final String RAJASTHAN_CLIENT_KEY = "RJ9876ASK333908";

    public final static String HELMET_DETECTION_URL = "http://localhost:30001/";
    // Server url
    public final static String SERVER_URL = "http://172.22.202.51:8080/";
    public static final String AES_KEY = "B374A26A71490437AA024E4FADD5B497FDFF1A8EA6FF12F6FB65AF2720B59CCF";
    /**
     * TO GET IMAGE
     **/
    // TO send reset link mail //NEED to change while making build
    // public final static String _URL = "http://193.164.132.67:8080/";
//    public final static String _URL = "https://10.11.1.11/";

    public final static String _URL = "https://echallan.smartcityjhansi.com/";
    public final static String CONTEXT_PATH = "eTmcsWeb";
    // public final static String CLOUD_API_URL = "http://192.168.1.162:8083/";

    // public final static String _URL = "http://18.218.58.195:8080/";
    public final static String CLOUD_API_URL = "http://18.218.58.195:8080/eCloud/";
    public final static int PORT = 8080;// used to send email to reset password
    public final static boolean isLocalHost = false;

    /**
     * OPENSTREETMAP URL
     **/
    public final static String OPEN_STREET_URL = "https://nominatim.openstreetmap.org/";
    public final static int RECORD_LIMIT = 1000;
    // Status code
    public final static int SUCCESS_STATUS_CODE = 1;
    public final static int DUPLICATE_SYNC = 2;
    public final static int ERROR_STATUS_CODE = 0;
    public static final int ERROR = 11;
    public static final int INFO = 12;
    public static final int DEBUG = 13;
    public final static int INVALID_ACCESS_CODE = 4;

    public static final String WINDOW = "Window";
    public static final String LINUX = "Linux";

    // Directories
    public final static String CONFIG_DIRECTORY = "config";
    public final static String ROOT_DIRECTORY = "ETMCS-DIR";
    public final static String MOBLIE_ROOT_DIRECTORY = "Mobile-Dir";
    public final static String WEB_ROOT_DIRECTORY = "Web-Dir";

    public final static String Violations_IMAGE_DIRECTORY = "Violations";
    public final static String ISPEED_IMAGE_DIRECTORY = "Speed";
    public final static String RLVD_IMAGE_DIRECTORY = "Rlvd";
    public final static String ENPLATE_IMAGE_DIRECTORY = "Enplate";
    public final static String BLACKLIST_IMAGE_DIRECTORY = "BlackList";
    public final static String STOPLINE_IMAGE_DIRECTORY = "Stop_Line";
    public final static String WRONGDIR_IMAGE_DIRECTORY = "Wrong_Direction";
    public final static String ZEBRACROSS_IMAGE_DIRECTORY = "Zebracross";
    public final static String WRONGLANE_IMAGE_DIRECTORY = "Wrong_Lane";
    public final static String LOG_DIRECTORY = "log";
    public final static String USER_LOG_DIRECTORY = "Userlog";
    public final static String VAHAN_LOG_DIR = "Vahanlog";
    public final static String NIC_LOG_DIR = "Nic_log";
    public final static String MOBILE_CHALLAN_IMAGE_DIRECTORY = "Challan_Image";
    public final static String SYSTEM_CHALLAN_IMAGE_DIRECTORY = "Challan_Image";
    public final static String MOBILE_VIOLATION_IMAGE_DIRECTORY = "Violation_Image";
    public final static String LICENSE_DIRECTORY = "License";
    public final static String VIDEO_DIRECTORY = "Video";

    public final static String TARS_IMAGE_DIRECTORY = "Tars";
    public final static String TARS_LOG_DIRECTORY = "Tars_log";

    // Vahan integration
    public static final String VEHICLE_API_KEY = "abc@123";
    public static final String SOAP_END_POINT_URL = "http://182.50.155.23/echallan/VahanAPI.asmx";
    public static final String SOAP_ACTION = "http://tempuri.org/getDetails";
    public static final String NAMESPACE = "http://tempuri.org/";
    // violation type
    public final static String ISPEED = "ISPEED";
    public final static String ENPLATE = "ENPLATE"; // or ANPR
    public final static String RLVD = "RED";
    public final static String Violations = "Violations";
    public final static String RED_STOPLINE = "RED_STOPLINE";
    public final static String WRONGDIR = "WRONGDIR";
    public final static String RED_ZEBRACROSS = "RED_ZEBRACROSS";
    public final static String WRONGLANE = "WRONGLANE";
    public final static String MOBILE_CHALLAN = "MobileChallan";
    public final static String MOBILE_VIOLATION = "mobileViolation";
    public final static String WEB_CHALLAN = "WebChallan";
    public final static String WEB_VIOLATION = "WebViolation";
    public final static String SERVER = "SERVER";
    public final static String NOHELMET = "NOHELMET";
    public final static String TRIPLERIDE = "TRIPLERIDE";
    public final static String LANECHANGE = "LANECHANGE";
    public final static String SPEED = "SPEED";  //SPEED -> for average speed system
    public final static String BLACKLIST = "BLACKLIST";
    
    public final static String USINGMOB = "USINGMOB";
    public final static String NOSEATBELT = "NOSEATBELT";

    // Default package
    public final static String DEFAULT_PACKAGE = "com.traffsys.etmcswebserverapi.";
    public final static String DEFAULT_MODEL_PACKAGE = "com.traffsys.etmcswebserverapi.models.";

    public final static int TOKKEN_SIZE = 10;
   
    public static final String AES_KEY_NMMC_DEV = "RY523aN1ePaNvxnG";
    public static final String AES_IV_NMMC_DEV = "EfdC2Q85bT93DxYc";

    public static final String AES_KEY_NMMC_PROD = "RY523aN1ePaNvxnG";
    public static final String AES_IV_NMMC_PROD = "EfdC2Q85bT93DxYc";

    // User's log key
    public final static int PASSWORD_CHANGE_LOG = 31;
    public final static int LOGIN_LOG = 32;
    public final static int LOGOUT_LOG = 33;

    // public final static int DELETE_RECORD_DAYS = 90;
    public final static int DELETE_RECORD_MONTH = -3;
    public final static int DELETE_INVALID_RECORD_DAYS = -15;
    /**
     * VIOLATION SOURCE
     **/
    public final static String SOURCE_WEB = "Web";
    public final static String SOURCE_MOBILE = "Mobile";

    public final static boolean IS_CLOUD = false;
    public static final String EMAIL = "nikhoney27@gmail.com";

    public final static long flag = 1;
    public static final String WORKING_DIR = "/opt";

    public static final String CONFIG_DIR = "/opt";

    public static final String HH_APK_DIRECTORY = "APKUpdate";

    public static final String WHITELIST = "WHITELIST";


    /******** Deplpoyment city mapping *********/
    public static final String JHANSI = "JHANSI";
    public static final String DEHRADUN = "DDN";
    public static final String DEHRADUN_UAT = "DDNUAT";
    public static final String DEHRADUN_UAT_TARS = "DDNUAT_TARS";
    public static final String DEHRADUN_TARS = "DDNTARS";
    public static final String GWALIOR = "GWA";
    public static final String CHANDIGARHA = "CHGA";
    public static final String CHANDIGARH = "CHG";
    public static final String OSM = "OSM";
    public static final String SHAHJAHANPUR = "SPN";
    public static final String FIROZABAD = "FZD";
    public static final String GORAKHPUR = "GKP";
    public static final String AYODHYA = "AYO";
    public static final String MATHURA = "MATH";
    public static final String MEERUT = "MEE";
    public static final String NMMCA = "NMMCA";
    public static final String NMMCE = "NMMCE";

    public static final String BILASPURE = "BILE";
    public static final String BILASPURA = "BILA";

    public static final String MORADABAD = "MOR";
    public static final String MORADABADA = "MORA";
    public static final String MORADABADE = "MORE";
    public static final String CHENNAI = "CHEN";

    public static final String JODHPUR = "Jodhpur";
    public static final String JAIPUR = "Jaipur";
    public static final String KOTA = "Kota";

    public static final String AAB = "AAB";
    /*******************************************/


    public static final String DBMSSQL = "MSSQL";
    public static final String DBMYSQL = "MYSQL";
    public static final String INVALID_COUNT = "invalidcount";
    public static final String VAHAN_ACCESS_TOKKEN_URL = "https://delhigw.napix.gov.in/nic/parivahan//oauth2/token";
    public static final String ZEBRACROSS = "ZEBRACROSS";
    public static final String SHIVMOGGA = "SHIV";
    public static final String AUTHORISE_MESSAGE = "You are not authorised for this service";
    public static final String INVALID_ACCESS_MSG = "Invalid access";


    public static boolean IS_BLACKLIST_REQUEST = true;
    public final static boolean IS_VIDEO_REQUEST = false;

    public final static String DUPLICATE_CHALLAN = "DUPLICATE";

    public static long LAST_BLACKLIST_ID = 0;

    public static String LAST_RECORD_TIME = null;
    public static Map<Integer, String> lastRecordMap = new HashMap<>();

    public static final boolean IS_AABMATICA_VAHAN = false;

    public static final boolean IS_RAJASTHAN_VAHAN = true;

  //NEW-ETMCS
    /**
     * PAYMENT E-MITRA URL
     **/
    public static final String RAJ_EMITRA_URL = "http://cescrajasthan.co.in/jascnaesr/emitra/bhi/paymentinfo.php";

    /**
     * KEY USED TO GET CHALLANNO
     **/
    public static String LAST_CHALLAN_NO = null;
    public static Date LAST_CHALLAN_DATE = null;
    public static int CHALLAN_COUNT = 0;

    public static final boolean CHECK_VEHICLE_SEQUENCE = true;

    public static final boolean DETECT_OBJECT = true;
    public static final boolean BEFORE_INSERT_DETECT_HELMET = true;

    public static final boolean ENABLE_MOBILE_NOTIFICATION = true;

    public static boolean _JUNCTION_APPROACH = false;// TRUE for kanpur

    public static final boolean YEAR_MONTH_DIR = true;

    public static final boolean SAVE_USER_LOG = true;

    public static final boolean APP_ACTION_LOG = false;

    public static final String SUCCESS_API_MESSGAE = "Successfully fetched";


    public static final String MerchantId = "1001121";

    public static final String AggregatorId = "SBIEPAY";

    public static final String ENG_SERVER_IP = "192.168.0.11";
    public static final String ENG_SERVER_USERNAME = "etmcs";
    public static final String ENG_SERVER_PWD = "Android@3332";

    public static final boolean IS_PHQ_DEPLOYMENT = false;

    //ACTIVE DIRECTORY
    public static final boolean isActiveDirectory = true;
    public final static String ActiveDirectoryDomainName = "uksdc.local";
    public final static String ActiveDirectoryURL = "ldap://10.67.49.211:389/";

    //NEW-ETMCS
    public static final String PUSH_CHALLAN_NMMC_STAGING = "http://preprod.mahatrafficechallan.in/CCTV-Expose-API-Global/cctvglobalapi.json";
  //NEW-ETMCS
    public static final String PUSH_CHALLAN_NMMC_PROD = "https://cctv.mahatrafficechallan.gov.in/MH-Echallan-CCTV-Expose-API-1.0.0/cctvglobalapi.json";
    
  //NEW-ETMCS
  //Live Server
    public static final String NIC_PUSH_LIVE_URL = "https://itmschallan.parivahan.gov.in/pushws/api/echallan/pushdata/";
  //NEW-ETMCS
    //Staging server
    public static final String NIC_PUSH_STAG_URL = "https://staging.parivahan.gov.in/pushws/api/echallan/pushdata/";
  //NEW-ETMCS
    public static final String NIC_PUSH_AUTH_KEY = null;
  //NEW-ETMCS ALL BELOW
	public static final String SMS_GATEWAY_DEHRADUN_URL = "https://procomsolution.in/pushsms.php";
	public static final String SMS_GATEWAY_USERNAME = "UKTRAFFIC";
	public static final String SMS_GATEWAY_PASSWORD = "28474oa99zvtqcgpi";
	
}
