package edu.kis.powp.jobs2d.canvas;

/**
 * Factory class for creating CanvasFormat instances.
 * Provides methods for creating ISO standard paper formats (A and B series)
 * as well as custom formats with user-defined dimensions.
 */
public class CanvasFormatFactory {

	/**
	 * Creates a B5 ISO format canvas (176 x 250 mm).
	 * 
	 * @return CanvasFormat instance representing B5 format.
	 */
	public static CanvasFormat createB5() {
		return new IsoCanvasFormat("B5", 176, 250);
	}

	/**
	 * Creates a B4 ISO format canvas (250 x 353 mm).
	 * 
	 * @return CanvasFormat instance representing B4 format.
	 */
	public static CanvasFormat createB4() {
		return new IsoCanvasFormat("B4", 250, 353);
	}

	/**
	 * Creates an A1 ISO format canvas (594 x 841 mm).
	 * 
	 * @return CanvasFormat instance representing A1 format.
	 */
	public static CanvasFormat createA1() {
		return new IsoCanvasFormat("A1", 594, 841);
	}

	/**
	 * Creates an A2 ISO format canvas (420 x 594 mm).
	 * 
	 * @return CanvasFormat instance representing A2 format.
	 */
	public static CanvasFormat createA2() {
		return new IsoCanvasFormat("A2", 420, 594);
	}

	/**
	 * Creates an A3 ISO format canvas (297 x 420 mm).
	 * 
	 * @return CanvasFormat instance representing A3 format.
	 */
	public static CanvasFormat createA3() {
		return new IsoCanvasFormat("A3", 297, 420);
	}

	/**
	 * Creates an A4 ISO format canvas (210 x 297 mm).
	 * 
	 * @return CanvasFormat instance representing A4 format.
	 */
	public static CanvasFormat createA4() {
		return new IsoCanvasFormat("A4", 210, 297);
	}

	/**
	 * Creates a custom canvas format with specified dimensions.
	 * 
	 * @param width  Width of the canvas in mm.
	 * @param length Length of the canvas in mm.
	 * @return CanvasFormat instance with custom dimensions.
	 */
	public static CanvasFormat createCustom(int width, int length) {
		return new CustomCanvasFormat(width, length);
	}

	private static class IsoCanvasFormat implements CanvasFormat {
		private final String name;
		private final int width;
		private final int length;

		IsoCanvasFormat(String name, int width, int length) {
			this.name = name;
			this.width = width;
			this.length = length;
		}

		@Override
		public int getWidth() {
			return width;
		}

		@Override
		public int getLength() {
			return length;
		}

		@Override
		public String getName() {
			return name;
		}
	}

	private static class CustomCanvasFormat implements CanvasFormat {
		private final int width;
		private final int length;

		CustomCanvasFormat(int width, int length) {
			this.width = width;
			this.length = length;
		}

		@Override
		public int getWidth() {
			return width;
		}

		@Override
		public int getLength() {
			return length;
		}

		@Override
		public String getName() {
			return "Custom (" + width + "x" + length + ")";
		}
	}
}

