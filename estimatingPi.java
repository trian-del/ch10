public class estimatingPi {
	public static void main(String[] args) {
		Fraction MILU = new Fraction( 355, 113 );
		final double EPSILON = Math.abs( Math.PI - MILU.toDouble() );
		Fraction ans = new Fraction();
		int num=ans.getNum(), denom = ans.getDenom();
		while(Math.abs( Math.PI - ans.toDouble() ) >= EPSILON) {
			if(ans.toDouble()<=MILU.toDouble()) {
				num++;
				ans.setNumerator(num);
			} else {
				denom++;
				ans.setDenominator(denom);
			}
		}
		System.out.println(ans);
	}
}
