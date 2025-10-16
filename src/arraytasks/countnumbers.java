package arraytasks;
public class countnumbers {
	public static void main(String[] args) {
	   int[] array={1, -1, 0, -2, -3};
		int positive = 0;
		int negative = 0;
		int zeros = 0;
		for(int i=0; i<array.length;i++) {			
			if (array[i]>0) {
			positive++;	
			//System.out.println("positive numbers:"+positive);
			}
		else if(array[i]<0){
			negative++;
		//System.out.println("negative numbers:" +  negative);
			}
			else if(array[i]==0) {
				zeros++;
				//System.out.println("zeros:" + zeros);
				}
		}
		System.out.println("positive numbers" + positive );
		System.out.println( "negative numbers:"+ negative);
		System.out.println("zeros:"+zeros);
		}
}
