package training5.account;

import java.util.ArrayList;
import java.util.List;

public class MainClass {
	public static void main(String[] args) {
		SavingAccount s1=new SavingAccount("88978763", "riswan", 10000, 1000);
		ProcessAccount ps=new ProcessAccount();
		ps.disPlayAcccountInfo(s1);
		Account sb2=(SavingAccount) new Account("6675423", "ussain", 789789);
		
		List<Account> list=new ArrayList();
		list.add(new SavingAccount("87564453", "usssain khan", 34565, 10));
		list.add(new CurrentAccount());
		list.add(s1);
		for(Account act:list) {
			if(act instanceof SavingAccount) {
				SavingAccount sa=(SavingAccount) act;
			}else if(act instanceof CurrentAccount) {
				CurrentAccount ca=(CurrentAccount)act;
			}
		}

	}
}
