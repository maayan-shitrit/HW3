package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private int degree;
	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.degree = 0;
		coefficients = new double[1];
		coefficients[0] = 0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		boolean seenHighest = false;
		for (int i = coefficients.length - 1; i >= 0; i--) {
			if (!seenHighest && coefficients[i] != 0) {
				this.degree = i;
				this.coefficients = new double[i + 1];
				seenHighest = true;
			}
			if (seenHighest) this.coefficients[i] = coefficients[i];
		}

		if (seenHighest == false) {
			this.degree = 0;
			this.coefficients = new double[1];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n > coefficients.length - 1) return 0;
		return coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n > this.degree && c == 0) return;
		if (n > this.degree) {
			double[] newCoefficients = new double[n + 1];
			System.arraycopy(this.coefficients, 0, newCoefficients, 0, this.degree + 1);
			newCoefficients[n] = c;
			this.coefficients = newCoefficients;
			this.degree = n;
			return;
		}

		if (c == 0 && n == this.degree) {
			for (int i = n - 1; i >= 0; i--) {
				if (this.coefficients[i] != 0) {
					int secondDeg = i;
					double[] newCoefficients = new double[secondDeg + 1];
					System.arraycopy(this.coefficients, 0, newCoefficients, 0, secondDeg + 1);
					this.coefficients = newCoefficients;
					this.degree = secondDeg;
					return;
				}
			}			
			this.coefficients = new double[1];
			this.coefficients[0] = 0;
			this.degree = 0;
			return;
		}

		this.coefficients[n] = c;		
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxLength = Math.max(this.coefficients.length, polynomial.coefficients.length);
		int minLength = Math.min(this.coefficients.length, polynomial.coefficients.length);
		double[] addedCoefficients = new double[maxLength];
		for (int i = 0; i < minLength; i++) {
			addedCoefficients[i] = this.coefficients[i] + polynomial.getCoefficient(i);
		}
		if (this.coefficients.length == maxLength) {
			 System.arraycopy(this.coefficients, minLength, addedCoefficients, minLength, maxLength - minLength);
		}
		else {
			System.arraycopy(polynomial.coefficients, minLength, addedCoefficients, minLength, maxLength - minLength);
		}
		
		return new Polynomial(addedCoefficients);
	}



	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if (a == 0) {
			return new Polynomial();
		}
		double[] result = new double[this.coefficients.length];
		for (int i = 0; i < result.length; i++) {
			result[i] = a * this.coefficients[i];
		}
		return new Polynomial(result);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0;
		for (int i = 0; i < this.coefficients.length; i++) {
			result += coefficients[i] * (Math.pow(x, i));
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.degree == 0) return new Polynomial();
		double[] result = new double[this.coefficients.length - 1];
		for (int i = 1; i < this.coefficients.length; i++) {
			result[i - 1] = i * this.coefficients[i];
		}
		return new Polynomial(result);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivative = this.getFirstDerivation();
		double firstDerivativeValue = firstDerivative.computePolynomial(x);
		double secondDerivativeValue = this.getFirstDerivation().getFirstDerivation().computePolynomial(x);
		return firstDerivativeValue == 0 && secondDerivativeValue != 0;
	}
}
