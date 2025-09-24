	package POM;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class LoginPOMPage {
		
		//Declaration
		@FindBy(id="name")
		private WebElement nameTF;
		
		@FindBy(id="email")
		private WebElement emailTF;
		
		@FindBy(id="password")
		private WebElement passwordTF;
		
		@FindBy(xpath="//button[text()='Register']")
	    private WebElement RegisterBtn;
	    
		//Initialization
		public LoginPOMPage(WebDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
		
		//UtiLization


		public WebElement getNameTF() {
			return nameTF;
		}

		public WebElement getEmailTF() {
			return emailTF;
		}

		public WebElement getPasswordTF() {
			return passwordTF;
		}

		public WebElement getRegisterBtn() {
			return RegisterBtn;
		}
		
	}

