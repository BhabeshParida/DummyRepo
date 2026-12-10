package section2;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

public class AccessDesktopApps {
	public static void main(String[] args) throws AWTException, InterruptedException {
		String str="Notepad";
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_WINDOWS);
		r.keyRelease(KeyEvent.VK_WINDOWS);
		Thread.sleep(2000);
		char ch[]=str.toCharArray(); //['N','o','t','e','p','a','d']e
		for(char c:ch)
		{
			int keycode=KeyEvent.getExtendedKeyCodeForChar(c);
			r.keyPress(keycode);
			r.keyRelease(keycode);
			Thread.sleep(2000);
		}
		Thread.sleep(2000);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		
	}

}

