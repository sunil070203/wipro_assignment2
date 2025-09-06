package com.abastact1.dms;
abstract class cgovt{
	void imcgov() {
			System.out.println("i'm from concrete method");
	}
	
	abstract void  action_to_taken();
}

class ap extends cgovt{
	
//	super.imcgovt();
	@Override
	void  action_to_taken() {
		System.out.println("Yes we are having heavy rains");
	}
}
class ts extends cgovt{
	
	void  action_to_taken() {
		System.out.println("Yes don't have any rains");
	}
}

public class adstracctmethod {

	public static void main(String[] args) {
			ap ap = new ap();
			ap.action_to_taken();
			
			ts ts = new ts();
			ts.action_to_taken();
	}

}
