package assesment.hospital;

import java.util.ArrayList;
import java.util.List;

public class BookAppoinment {
	public static void main(String[] args) {
		AppoinmentSlot slot=new AppoinmentSlot(new Pateint(2));
		AppoinmentSlot slot2=new AppoinmentSlot(new Pateint(7));
		
		List<AppoinmentSlot> slotss=new ArrayList<AppoinmentSlot>();
		slotss.add(slot);
		slotss.add(slot2);
		for(AppoinmentSlot slott:slotss) {
			if(slott.getPatient().getSeverity()>0 && slott.getPatient().getSeverity()<=5) {
				GeneralPhysician g=new GeneralPhysician();
				g.consult(slot.getPatient());
			}else if(slott.getPatient().getSeverity()>5 && slott.getPatient().getSeverity()<=10) {
				Surgeon s=new Surgeon();
				s.consult(slott.getPatient());
			}
		}
		
	}
}
