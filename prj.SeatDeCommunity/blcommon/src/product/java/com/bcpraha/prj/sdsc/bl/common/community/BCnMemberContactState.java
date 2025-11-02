package com.bcpraha.prj.sdsc.bl.common.community;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnMemberContactState}
 * </p>
 * <p>
 * Description: The member contact state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29. 11. 2016 10:43:51
 * @version $Rev$
 */
@PlEnum(generateConstants = true)
public enum BCnMemberContactState implements BCiPersistentItem<String> {
	
	INCOMING_REQUEST("I", "Incoming contact request"),
	OUTGOING_REQUEST("O", "Outgoing contact request"),
	ACCEPTED("A", "Contact request accepted"),
	REFUSED("F", "Contact request refused"),
	DELETED("D", "Contact has been deleted");

	private final String itemCode;
	private final String text;

	BCnMemberContactState(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	/**
	 * Finds item according to the code
	 * 
	 * @param aItemCode Internal code
	 * @return the item or <code>null</code>
	 */
	public static BCnMemberContactState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnMemberContactState.values(), aItemCode);
	}

}
