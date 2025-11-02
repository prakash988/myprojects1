package com.bcpraha.prj.sdsc.bl.common.resource;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnImageType}
 * </p>
 * <p>
 * Description: Image (size) type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 365 $
 * @date 14.10.2016 14:45:06
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnImageType implements BCiPersistentItem<String> {

	SMALL("S", "Small", 128, 128),
	MEDIUM("M", "Medium", 640, 480),
	LARGE("L", "Large", 1920, 1080),
	ORIGINAL("O", "Original", -1, -1);

	private final String itemCode;
	private final String text;
	private final int width;
	private final int height;

	BCnImageType(String aItemCode, String aText, Integer aWidth, Integer aHeight) {
		itemCode = aItemCode;
		text = aText;
		width = aWidth;
		height = aHeight;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	/**
	 * Gets image width
	 *
	 * @return image width
	 */
	public int getWidth() {
		return width;
	}

	/**
	 * Gets image height
	 *
	 * @return image height
	 */
	public int getHeight() {
		return height;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnImageType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnImageType.values(), aItemCode);
	}

}
