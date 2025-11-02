package com.bcpraha.prj.psafs.bl.common.protocol;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolMassOperationType}
 * </p>
 * <p>
 * Description: Protocol mass operation type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.06.2023 10:54
 */

@PlEnum(generateConstants = true)
public enum BCnProtocolMassOperationType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	PROTOCOL_CREATION(
			"PC",
			"New protocol",
			null,
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONTYPE_NEW,
			null,
			BCnProtocolMassOperationGroupType.PROTOCOL_BASE_CONDITION),
	PROTOCOL_CREATION_FOR_CUSTOMER(
			"CC",
			"New protocol",
			"Multi-Brand Protocols",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONTYPE_NEW,
			null,
			BCnProtocolMassOperationGroupType.PROTOCOL_BASE_CONDITION),
	PROTOCOL_UPDATE(
			"PU",
			"Protocol update",
			"BC-UPDATE",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONTYPE_PROTOCOLUPDATE,
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONTYPE_PROTOCOLUPDATEDESCR,
			BCnProtocolMassOperationGroupType.PROTOCOL_BASE_CONDITION),
	ADD_LEASERS(
			"AL",
			"Add leasers",
			"Add Leasers",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONTYPE_ADDLEASERS,
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONTYPE_ADDLEASERSDESCRIPTI,
			BCnProtocolMassOperationGroupType.GLOBAL),
	PROTOCOL_VALIDITY_UPDATE(
			"TP",
			"Protocol validity update",
			"Extend/Terminate Protocols",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONTYPE_PROTOCOLVALIDITYUPD,
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONTYPE_PROTOCOLVALIDITYUPD1,
			BCnProtocolMassOperationGroupType.GLOBAL);

	private final String itemCode;
	private final String text;
	private final String operationCode;
	private final BCiResourceKey localizationKey;
	private final BCiResourceKey descriptionLocalizationKey;

	private final BCnProtocolMassOperationGroupType operationGroupType;

	BCnProtocolMassOperationType(
			String aItemCode,
			String aText,
			String aOperationCode,
			BCiResourceKey aLocalizationKey,
			BCiResourceKey aDescriptionLocalizationKey,
			BCnProtocolMassOperationGroupType aOperationGroupType) {
		itemCode = aItemCode;
		text = aText;
		operationCode = aOperationCode;
		localizationKey = aLocalizationKey;
		descriptionLocalizationKey = aDescriptionLocalizationKey;
		operationGroupType = aOperationGroupType;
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

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @return description localization key
	 */
	public BCiResourceKey getDescriptionLocalizationKey() {
		return descriptionLocalizationKey;
	}

	/**
	 * @return operation code
	 */
	public String getOperationCode() {
		return operationCode;
	}

	/**
	 * @return the operationGroupType
	 */
	public BCnProtocolMassOperationGroupType getOperationGroupType() {
		return operationGroupType;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnProtocolMassOperationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolMassOperationType.values(), aItemCode);
	}

	/**
	 * Gets the list of operation types for the given group
	 *
	 * @param aOperationGroupType the operation group type
	 * @return the list of operation types
	 */
	public static List<BCnProtocolMassOperationType> getOperationTypeList(BCnProtocolMassOperationGroupType aOperationGroupType) {
		return Arrays.stream(BCnProtocolMassOperationType.values())
				.filter(e -> e.getOperationGroupType().equals(aOperationGroupType))
				.collect(Collectors.toList());
	}
}