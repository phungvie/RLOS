package vn.com.vrb.common;

import com.ibm.broker.plugin.MbPolicy;

public class PolicyUtils {
	
	
	public static String getPolicyVar(String policyName, String policyVar){
		String result=null;
		try {
			MbPolicy myPol=MbPolicy.getPolicy("UserDefined",policyName);
			result=myPol.getPropertyValueAsString(policyVar);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return result;
	}

}
