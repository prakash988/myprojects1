package com.bcpraha.prj.hdsm.bl.common.planer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;

/**
 * <p>
 * Title: {@link BCnModellSetGruppe}
 * </p>
 * <p>
 * Description: Model set gruppe which represent type of planer LW/VFW
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/5/2019 7:13 AM
 */
/* NPTASK ladislav.nagy 03.05.2020 16:26  Rename to BCnModellSetGruppeTyp */
@PlEnum(generateConstants = true)
public enum BCnModellSetGruppe implements BCiPersistentItem<String> {

	LW("LW"),
	VFW("VFW"),
	RF("RF"),
	FBC_VFW("FBC-VFW"),
	VFW_FILLIALEN("VFW_FILLIALEN");

	private final String itemCode;

	BCnModellSetGruppe(String aItemCode) {
		itemCode = aItemCode;
	}

	@Override
	public String getText() {
		return itemCode;
	}

	@Override
	public String getName() {
		return itemCode;
	}

	/**
	 * @return item code
	 */
	public String  getItemCode() {
		return itemCode;
	}

	/**
	 * @param aModellSetGruppe
	 * @return
	 */
	public static BCnJvzType getJVZType(BCnModellSetGruppe aModellSetGruppe) {

		switch (aModellSetGruppe) {
		case LW:
			return BCnJvzType.LW;
		case VFW:
			return BCnJvzType.VFW;
		case VFW_FILLIALEN:
			return BCnJvzType.VFW;
		case FBC_VFW:
			return BCnJvzType.VFW; // Do not use any special FBC-VFW-Jvz Einstufung, but use VFW-JVZ-Einstufung
		default:
			throw BCsExceptionFactory.illegalArgumentException("Unsupported JvzTyp request.", null);
		}
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnModellSetGruppe findItem(String aItemCode) {
		return BCsCommonUtils.findItem(values(), aItemCode);
	}

}
