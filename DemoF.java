class DemoF
{

	protected void finalize() throws Throwable {
        System.out.println("Finalize method called before object is garbage collected.");
    }

}
