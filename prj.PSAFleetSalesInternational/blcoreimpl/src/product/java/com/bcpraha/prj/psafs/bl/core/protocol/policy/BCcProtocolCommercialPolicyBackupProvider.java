package com.bcpraha.prj.psafs.bl.core.protocol.policy;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvRegexReader;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvSimpleWriter;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBonusType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCreationStrategy;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.common.splitter.BCcExternalOrderedDataSplitter;
import com.bcpraha.prj.psafs.bl.core.extsys.common.splitter.BCiExternalDataSplitter;
import com.bcpraha.prj.psafs.bl.core.protocol.policy.data.BCcCarModelAttributeData;
import com.bcpraha.prj.psafs.bl.core.protocol.policy.data.BCcCarModelData;
import com.bcpraha.prj.psafs.bl.core.protocol.policy.data.BCcCarModelNumberSequenceData;
import com.bcpraha.prj.psafs.bl.core.protocol.policy.data.BCcCarModelSetData;
import com.bcpraha.prj.psafs.bl.core.protocol.policy.data.BCcCarModelSetItemData;
import com.bcpraha.prj.psafs.bl.core.protocol.policy.data.BCcPromoCodeData;
import com.bcpraha.prj.psafs.bl.core.protocol.policy.data.BCcPromoCodeGroupData;
import com.bcpraha.prj.psafs.bl.core.protocol.policy.data.BCcProtocolBaseConditionCarModelData;
import com.bcpraha.prj.psafs.bl.core.protocol.policy.data.BCcProtocolBaseConditionData;
import com.bcpraha.prj.psafs.bl.core.protocol.policy.data.BCcProtocolBaseConditionPromoCodeData;
import com.bcpraha.prj.psafs.bl.core.protocol.policy.data.BCcProtocolNumberSequenceData;
import com.bcpraha.prj.psafs.bl.core.protocol.policy.data.BCcProtocolTypeData;
import com.bcpraha.prj.psafs.bl.core.protocol.policy.data.BCnProtocolCommercialPolicyBackupDataType;
import com.bcpraha.prj.psafs.bl.core.resource.BCsResourceUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceDataEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolCommercialPolicyBackupProvider}
 * </p>
 * <p>
 * Description: Protocol commercial policy backup provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.07.2021 12:37
 */
@Service
public class BCcProtocolCommercialPolicyBackupProvider extends BCcCommonCoreService implements BCiProtocolCommercialPolicyBackupProvider {

	private static final char DELIMITER = ';';
	private static final String VALUE_WRAPPER = "\"";
	private static final String ENCODING = "UTF-8";
	private static final int PROVIDER_VERSION = 4;

	@Override
	public void importData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aDocumentId,
			BCcProcessTask<Void> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);
		byte[] binaryData = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());

		ByteArrayInputStream headerIs = new ByteArrayInputStream(binaryData);
		try (BufferedReader br = new BufferedReader(new InputStreamReader(headerIs))) {
			String header = br.readLine();
			validateHeader(header, marketMandantEO);
		}
		catch (IOException aE) {
			throw new IllegalStateException("Wrong header of the imported file");
		}

		ByteArrayInputStream is = new ByteArrayInputStream(binaryData);

		BCiExternalDataSplitter<BCnProtocolCommercialPolicyBackupDataType> dataSplitter = new BCcExternalOrderedDataSplitter<>();
		dataSplitter.setBufferSize(1000);

		try {
			dataSplitter.parse(
					line -> {
						String value = line.split("" + DELIMITER)[0];
						if (value != null) {
							String dataTypeName = StringUtils.substringBetween(value, VALUE_WRAPPER);
							if (dataTypeName == null) {
								dataTypeName = value;
							}
							try {
								BCnProtocolCommercialPolicyBackupDataType dataType = BCnProtocolCommercialPolicyBackupDataType.valueOf(dataTypeName);
								return dataType;
							}
							catch (IllegalArgumentException ex) {
								return BCnProtocolCommercialPolicyBackupDataType.UNKNOWN;
							}
						}
						return BCnProtocolCommercialPolicyBackupDataType.UNKNOWN;
					},
					is,
					ENCODING,
					(aDataType, aIs) -> {
						if (!aDataType.isSupported()) {
							return;
						}

						switch (aDataType) {

						case PROMO_CODE:
							BCiCsvParser<BCcPromoCodeData, BCcPromoCodeData> promoCodeParser = createCsvParser(BCcPromoCodeData.class);
							List<BCcPromoCodeData> promoCodeList = promoCodeParser.parse(aIs);
							promoCodeList.stream()
									.map(pcb -> handlePromoCodeData(
											pcb,
											new BCcPromoCodeEO(),
											marketMandantEO,
											userEO,
											currentDate))
									.forEach(protocolDAO::insertPromoCode);
							break;
						case PROMO_CODE_GROUP:
							BCiCsvParser<BCcPromoCodeGroupData, BCcPromoCodeGroupData> promoCodeGroupParser = createCsvParser(BCcPromoCodeGroupData.class);
							List<BCcPromoCodeGroupData> promoCodeGroupList = promoCodeGroupParser.parse(aIs);
							promoCodeGroupList.stream()
									.filter(pcgb -> protocolDAO.findPromoCodeGroup(pcgb.getPromoCodeGroupName()) == null)
									.map(pcgb -> handlePromoCodeGroupData(
											pcgb,
											new BCcPromoCodeGroupEO(), userEO, currentDate))
									.forEach(protocolDAO::insertPromoCodeGroup);
							break;
						case CAR_MODEL_SET:
							BCiCsvParser<BCcCarModelSetData, BCcCarModelSetData> carModelSetParser = createCsvParser(BCcCarModelSetData.class);
							List<BCcCarModelSetData> carModelSetList = carModelSetParser.parse(aIs);
							carModelSetList.stream()
									.map(cms -> handleCarModelSetData(
											cms,
											new BCcCarModelSetEO(),
											marketMandantEO,
											userEO,
											currentDate))
									.forEach(carModelDAO::insertCarModelSet);
							break;
						case CAR_MODEL_SET_ITEM:
							Map<String, BCcCarModelSetEO> carModelSetMap = new HashMap<>();

							BCiCsvParser<BCcCarModelSetItemData, BCcCarModelSetItemData> carModelSetItemParser = createCsvParser(BCcCarModelSetItemData.class);
							List<BCcCarModelSetItemData> carModelSetItemList = carModelSetItemParser.parse(aIs);
							carModelSetItemList.stream()
									.map(cms -> handleCarModelSetItemData(
											cms,
											new BCcCarModelSetItemEO(),
											marketMandantEO,
											carModelSetMap))
									.forEach(carModelDAO::insertCarModelSetItem);
							break;
						case CAR_MODEL:
							BCiCsvParser<BCcCarModelData, BCcCarModelData> carModelParser = createCsvParser(BCcCarModelData.class);
							List<BCcCarModelData> carModelList = carModelParser.parse(aIs);
							carModelList.stream()
									.map(cm -> handleCarModelData(
											cm,
											new BCcCarModelEO(),
											marketMandantEO,
											userEO,
											currentDate))
									.forEach(carModelDAO::insertCarModel);
							break;
						case CAR_MODEL_ATTRIBUTE:
							Map<String, BCcCarModelEO> carModelMap = new HashMap<>();

							BCiCsvParser<BCcCarModelAttributeData, BCcCarModelAttributeData> carModelAttributeParser = createCsvParser(
									BCcCarModelAttributeData.class);
							List<BCcCarModelAttributeData> carModelAttributeList = carModelAttributeParser.parse(aIs);
							carModelAttributeList.stream()
									.map(cma -> handleCarModelAttributeData(
											cma,
											new BCcCarModelAttributeEO(),
											marketMandantEO,
											carModelMap))
									.forEach(carModelDAO::insertCarModelAttribute);
							break;
						case PROTOCOL_TYPE:
							BCiCsvParser<BCcProtocolTypeData, BCcProtocolTypeData> protocolTypeParser = createCsvParser(BCcProtocolTypeData.class);
							List<BCcProtocolTypeData> protocolTypeList = protocolTypeParser.parse(aIs);
							protocolTypeList.stream()
									.map(pt -> handleProtocolTypeData(
											pt,
											new BCcProtocolTypeEO(),
											marketMandantEO,
											userEO,
											currentDate))
									.forEach(protocolDAO::insertProtocolType);
							break;
						case PROTOCOL_BASE_CONDITION:
							BCiCsvParser<BCcProtocolBaseConditionData, BCcProtocolBaseConditionData> protocolBaseConditionParser = createCsvParser(
									BCcProtocolBaseConditionData.class);
							List<BCcProtocolBaseConditionData> protocolBaseConditionList = protocolBaseConditionParser.parse(aIs);
							protocolBaseConditionList.stream()
									.map(pbc -> handleProtocolBaseConditionData(
											pbc,
											new BCcProtocolBaseConditionEO(),
											marketMandantEO,
											userEO,
											currentDate)
									)
									.forEach(protocolDAO::insertProtocolBaseCondition);
							break;
						case PROTOCOL_BASE_CONDITION_CAR_MODEL:
							Map<String, BCcProtocolBaseConditionEO> protocolBaseConditionMap = new HashMap<>();
							/* HPTASK simon.kohout 12.12.2022 23:53 add default values... */
							BCiCsvParser<BCcProtocolBaseConditionCarModelData, BCcProtocolBaseConditionCarModelData> protocolBaseConditionCarModelParser = createCsvParser(
									BCcProtocolBaseConditionCarModelData.class);
							List<BCcProtocolBaseConditionCarModelData> protocolBaseConditionCarModelList = protocolBaseConditionCarModelParser.parse(aIs);
							protocolBaseConditionCarModelList.stream()
									.map(pbccm -> handleProtocolBaseConditionCarModelData(
											pbccm,
											new BCcProtocolBaseConditionCarModelEO(),
											marketMandantEO,
											protocolBaseConditionMap))
									.forEach(protocolDAO::insertProtocolBaseConditionCarModel);
							break;
						case PROTOCOL_BASE_CONDITION_PROMO_CODE:
							BCiCsvParser<BCcProtocolBaseConditionPromoCodeData, BCcProtocolBaseConditionPromoCodeData> protocolBaseConditionPromoCodeParser = createCsvParser(
									BCcProtocolBaseConditionPromoCodeData.class);
							List<BCcProtocolBaseConditionPromoCodeData> protocolBaseConditionPromoCodeList = protocolBaseConditionPromoCodeParser.parse(
									aIs);
							protocolBaseConditionPromoCodeList.stream()
									.map(pbcpc -> handleProtocolBaseConditionPromoCodeData(
											pbcpc,
											new BCcProtocolBaseConditionPromoCodeEO(),
											marketMandantEO))
									.forEach(protocolDAO::insertProtocolBaseConditionPromoCode);
							break;
						case PROTOCOL_NUMBER_SEQUENCE:
							BCiCsvParser<BCcProtocolNumberSequenceData, BCcProtocolNumberSequenceData> protocolNumberSequenceParser = createCsvParser(
									BCcProtocolNumberSequenceData.class);
							List<BCcProtocolNumberSequenceData> protocolNumberSequenceList = protocolNumberSequenceParser.parse(aIs);
							protocolNumberSequenceList
									.forEach(pns -> handleProtocolNumberSequenceData(
											pns,
											marketMandantEO));
							break;
						case CAR_MODEL_NUMBER_SEQUENCE:
							BCiCsvParser<BCcCarModelNumberSequenceData, BCcCarModelNumberSequenceData> carModelNumberSequenceParser = createCsvParser(
									BCcCarModelNumberSequenceData.class);
							List<BCcCarModelNumberSequenceData> carModelNumberSequenceList = carModelNumberSequenceParser.parse(aIs);
							carModelNumberSequenceList
									.forEach(cmns -> handleCarModelNumberSequenceData(
											cmns,
											marketMandantEO));
							break;
						case HEADER:
							break;
						default:
							throw new IllegalStateException("Unknown data type: " + aDataType);
						}

						systemDAO.flush();
					});
		}
		catch (Exception aE) {
			throw new IllegalStateException("Import failed", aE);
		}
	}

	private void validateHeader(String aHeader, BCcMarketMandantEO aMarketMandantEO) {
		String[] splitHeader = aHeader.split("" + DELIMITER);
		if (splitHeader.length != 4) {
			throw new IllegalArgumentException("The inserted document format does not match the required format");
		}
		if (!StringUtils.substringBetween(splitHeader[0], VALUE_WRAPPER).equals(BCnProtocolCommercialPolicyBackupDataType.HEADER.name())) {
			throw new IllegalArgumentException("The inserted document does not have a header");
		}
		if (PROVIDER_VERSION != Integer.parseInt(StringUtils.substringBetween(splitHeader[1], VALUE_WRAPPER))) {
			throw new IllegalArgumentException("The inserted document was exported with a different version of the application");
		}
		if (!aMarketMandantEO.getMarket().getMarketCode().equals(StringUtils.substringBetween(splitHeader[2], VALUE_WRAPPER))) {
			throw new IllegalArgumentException("The inserted document was exported for a different Market than it is being imported");
		}
		if (!aMarketMandantEO.getMandant().getMandantCode().equals(StringUtils.substringBetween(splitHeader[3], VALUE_WRAPPER))) {
			throw new IllegalArgumentException("The inserted document was exported for a different Mandant than it is being imported");
		}
	}

	@Override
	public BCcDataId exportData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId, BCcProcessTask<BCcDataId> aProcessTask) {

		ByteArrayOutputStream bos = new ByteArrayOutputStream();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
		Writer w = new OutputStreamWriter(bos);

		String header = VALUE_WRAPPER + BCnProtocolCommercialPolicyBackupDataType.HEADER.name() + VALUE_WRAPPER
				+ DELIMITER
				+ VALUE_WRAPPER + PROVIDER_VERSION + VALUE_WRAPPER
				+ DELIMITER
				+ VALUE_WRAPPER + marketMandantEO.getMarket().getMarketCode() + VALUE_WRAPPER
				+ DELIMITER
				+ VALUE_WRAPPER + marketMandantEO.getMandant().getMandantCode() + VALUE_WRAPPER
				+ "\n";

		try {
			w.write(header);
			w.flush();
		}
		catch (IOException aE) {
			throw new IllegalStateException("Writing header failed");
		}

		// PROMO CODE
		List<BCcPromoCodeEO> promoCodeList = protocolDAO.getPromoCodeList(aMarketMandantId, null, null, null, null);

		List<BCcPromoCodeGroupEO> promoCodeGroupList = promoCodeList.stream()
				.map(BCcPromoCodeEO::getPromoCodeGroup)
				.filter(Objects::nonNull)
				.collect(Collectors.toList());

		serialize(
				BCcPromoCodeGroupData.class,
				promoCodeGroupList,
				bos,
				pcg -> fillPromoCodeGroupData(new BCcPromoCodeGroupData(), pcg));
		serialize(BCcPromoCodeData.class, promoCodeList, bos, pc -> fillPromoCodeData(new BCcPromoCodeData(), pc));

		// CAR MODEL

		List<BCcCarModelSetEO> carModelSetList = carModelDAO.getCarModelSetList(
				aMarketMandantId,
				null,
				null,
				BCnCarModelType.MANUAL,
				BCnCarModelType.IMPORT);
		List<BCcCarModelSetItemEO> carModelSetItemList = carModelSetList.stream()
				.flatMap(cms -> cms.getCarModelSetItemCollection().stream())
				.collect(Collectors.toList());

		List<BCcCarModelEO> carModelList = carModelDAO.getCarModelList(aMarketMandantId, BCnCarModelType.MANUAL, BCnCarModelType.IMPORT);
		List<BCcCarModelAttributeEO> carModelAttributeList = carModelList.stream()
				.flatMap(e -> e.getCarModelAttributeCollection().stream())
				.collect(Collectors.toList());

		serialize(BCcCarModelData.class, carModelList, bos, cms -> fillCarModelData(new BCcCarModelData(), cms));
		serialize(
				BCcCarModelAttributeData.class,
				carModelAttributeList,
				bos,
				cms -> fillCarModelAttributeData(new BCcCarModelAttributeData(), cms));
		serialize(
				BCcCarModelSetData.class,
				carModelSetList,
				bos,
				cms -> fillCarModelSetData(new BCcCarModelSetData(), cms));
		serialize(
				BCcCarModelSetItemData.class,
				carModelSetItemList,
				bos,
				cmsi -> fillCarModelSetItemData(new BCcCarModelSetItemData(), cmsi));

		// PROTOCOL TYPE

		List<BCcProtocolTypeEO> protocolTypeList = protocolDAO.getProtocolTypeList(aMarketMandantId, null);

		serialize(
				BCcProtocolTypeData.class,
				protocolTypeList,
				bos,
				pt -> fillProtocolTypeData(new BCcProtocolTypeData(), pt));

		// PROTOCOL BASE CONDITION
		List<BCcProtocolBaseConditionEO> protocolBaseConditionList = protocolDAO.getProtocolBaseConditionList(
				aMarketMandantId,
				null,
				null,
				null,
				null,
				null,
				null);

		List<BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelList = new ArrayList<>();
		List<BCcProtocolBaseConditionPromoCodeEO> protocolBaseConditionPromoCodeList = new ArrayList<>();
		for (BCcProtocolBaseConditionEO protocolBaseConditionEO : protocolBaseConditionList) {

			if (protocolBaseConditionEO.getCarModelSet() == null
					|| !(BCnCarModelType.MANUAL.equals(protocolBaseConditionEO.getCarModelSet().getCarModelSetType())
					|| BCnCarModelType.IMPORT.equals(protocolBaseConditionEO.getCarModelSet().getCarModelSetType()))) {
				continue;
			}
			List<BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelCollection = protocolBaseConditionEO.getProtocolBaseConditionCarModelCollection()
					.stream()
					.filter(e -> e.getProtocol() == null)
					.collect(Collectors.toList());

			protocolBaseConditionCarModelList.addAll(protocolBaseConditionCarModelCollection);
			protocolBaseConditionPromoCodeList.addAll(protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection());

		}

		serialize(
				BCcProtocolBaseConditionData.class,
				protocolBaseConditionList,
				bos,
				pbc -> fillProtocolBaseConditionData(new BCcProtocolBaseConditionData(), pbc));
		serialize(
				BCcProtocolBaseConditionCarModelData.class,
				protocolBaseConditionCarModelList,
				bos,
				pbccm -> fillProtocolBaseConditionCarModelData(new BCcProtocolBaseConditionCarModelData(), pbccm));
		serialize(
				BCcProtocolBaseConditionPromoCodeData.class,
				protocolBaseConditionPromoCodeList,
				bos,
				pbccm -> fillProtocolBaseConditionPromoCodeData(new BCcProtocolBaseConditionPromoCodeData(), pbccm));

		// SEQUENCES
		List<BCcCarModelNumberSequenceEO> carModelNumberSequenceList = carModelDAO.getCarModelNumberSequenceList(
				aMarketMandantId,
				BCnCarModelType.MANUAL,
				BCnCarModelType.IMPORT);
		serialize(
				BCcCarModelNumberSequenceData.class,
				carModelNumberSequenceList,
				bos,
				cmns -> fillCarModelNumberSequenceData(new BCcCarModelNumberSequenceData(), cmns));

		List<BCcProtocolNumberSequenceEO> protocolNumberSequenceList = protocolDAO.getProtocolNumberSequenceList(aMarketMandantId);
		serialize(
				BCcProtocolNumberSequenceData.class,
				protocolNumberSequenceList,
				bos,
				cmns -> fillProtocolNumberSequenceData(new BCcProtocolNumberSequenceData(), cmns));

		BCigdDocumentOTO newDoc = new BCcgdDocumentOTO();
		newDoc.setDocumentData(bos.toByteArray());
		newDoc.setDocumentExtension("csv");
		newDoc.setDocumentName("Commercial_policy_export"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd-HHmmss",
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale()));

		BCcDocumentEO documentEO = BCsResourceUtils.insertDocument(getDaoManager(), newDoc, true);
		return documentEO.getDocumentId();
	}

	private <T, S> void serialize(Class<T> aClz, List<S> aData, OutputStream aOutputStream, Function<S, T> aBeanConverter) {

		BCcCsvAnnotationTranslateMappingStrategy<T> mappingStrategy = new BCcCsvAnnotationTranslateMappingStrategy<>(
				aClz);

		BCcCsvSerializer<T> csvSerializer = new BCcCsvSerializer<>(
				mappingStrategy,
				BCcCsvSimpleWriter.class,
				Charset.forName(ENCODING));

		csvSerializer.setDelimiter(DELIMITER);
		csvSerializer.setValueWrapper(aValue -> VALUE_WRAPPER + aValue + VALUE_WRAPPER);

		try {
			csvSerializer.serialize(aOutputStream, aData, aBeanConverter);
		}
		catch (Exception ex) {
			throw new IllegalStateException(ex);
		}
	}

	protected <S, T extends S> BCiCsvParser<S, T> createCsvParser(Class<T> aClazz) {

		BCiCsvParser<S, T> csvParser = new BCcCsvParser<>(new BCcCsvAnnotationTranslateMappingStrategy<>(aClazz));

		Charset charset = Charset.forName(ENCODING);
		csvParser.setCharset(charset);
		csvParser.setReaderClass(BCcCsvRegexReader.class);
		csvParser.setDelimiter(DELIMITER);

		csvParser.setBarberCommand(aString -> {
			String s = aString;
			s = StringUtils.defaultIfEmpty(s == null ? null : s.trim(), null);
			return s;
		});

		csvParser.registerConverter(BCnCarModelAttributeState.class, (aValue, aMetadata) -> BCnCarModelAttributeState.valueOf(aValue));
		csvParser.registerConverter(BCnCarModelAttributeType.class, (aValue, aMetadata) -> BCnCarModelAttributeType.valueOf(aValue));
		csvParser.registerConverter(BCnDataOriginType.class, (aValue, aMetadata) -> BCnDataOriginType.valueOf(aValue));
		csvParser.registerConverter(BCnCarModelType.class, (aValue, aMetadata) -> BCnCarModelType.valueOf(aValue));
		csvParser.registerConverter(BCnDataOriginType.class, (aValue, aMetadata) -> BCnDataOriginType.valueOf(aValue));
		csvParser.registerConverter(BCnDataLifecycleState.class, (aValue, aMetadata) -> BCnDataLifecycleState.valueOf(aValue));
		csvParser.registerConverter(BCnProtocolBaseConditionState.class, (aValue, aMetadata) -> BCnProtocolBaseConditionState.valueOf(aValue));
		csvParser.registerConverter(BCnProtocolBonusType.class, (aValue, aMetadata) -> BCnProtocolBonusType.valueOf(aValue));
		csvParser.registerConverter(BCnProtocolBuybackType.class, (aValue, aMetadata) -> BCnProtocolBuybackType.valueOf(aValue));
		csvParser.registerConverter(BCnProtocolCarModelSetType.class, (aValue, aMetadata) -> BCnProtocolCarModelSetType.valueOf(aValue));
		csvParser.registerConverter(BCnProtocolCreationStrategy.class, (aValue, aMetadata) -> BCnProtocolCreationStrategy.valueOf(aValue));
		csvParser.registerConverter(BCnProtocolLevel.class, (aValue, aMetadata) -> BCnProtocolLevel.valueOf(aValue));
		csvParser.registerConverter(BCnProtocolSalesType.class, (aValue, aMetadata) -> BCnProtocolSalesType.valueOf(aValue));
		csvParser.registerConverter(
				BCnProtocolCommercialPolicyBackupDataType.class,
				(aValue, aMetadata) -> BCnProtocolCommercialPolicyBackupDataType.valueOf(aValue));

		return csvParser;
	}

	@Override
	public boolean resolveIsProtocolCommercialPolicyEmpty(BCcDataId aMarketMandantId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		long promoCodeCount = protocolDAO.getPromoCodeCount(aMarketMandantId, null, null, null, null);
		if (promoCodeCount > 0) {
			return false;
		}

		long carModelCount = carModelDAO.getCarModelCount(aMarketMandantId, BCnCarModelType.MANUAL, BCnCarModelType.IMPORT);
		if (carModelCount > 0) {
			return false;
		}

		long carModelSetCount = carModelDAO.getCarModelSetCount(aMarketMandantId, null, null, BCnCarModelType.MANUAL, BCnCarModelType.IMPORT);
		if (carModelSetCount > 0) {
			return false;
		}

		long protocolTypeList = protocolDAO.getProtocolTypeCount(aMarketMandantId, null);
		if (protocolTypeList > 0) {
			return false;
		}

		long protocolBaseConditionList = protocolDAO.getProtocolBaseConditionCount(
				aMarketMandantId,
				null,
				null,
				null,
				null,
				null);
		if (protocolBaseConditionList > 0) {
			return false;
		}

		return true;
	}

	private BCcPromoCodeData fillPromoCodeData(BCcPromoCodeData aPromoCodeData, BCcPromoCodeEO aPromoCodeEO) {

		BCcPromoCodeGroupEO promoCodeGroupEO = aPromoCodeEO.getPromoCodeGroup();

		aPromoCodeData.setPromoCode(aPromoCodeEO.getPromoCode());
		aPromoCodeData.setPromoCodeName(aPromoCodeEO.getPromoCodeName());
		aPromoCodeData.setPromoCodeGroupName(promoCodeGroupEO != null ? promoCodeGroupEO.getPromoCodeGroupName() : null);
		aPromoCodeData.setOriginType(aPromoCodeEO.getOriginType());
		aPromoCodeData.setState(aPromoCodeEO.getState());
		aPromoCodeData.setValidSince(aPromoCodeEO.getValidSince());
		aPromoCodeData.setValidUntil(aPromoCodeEO.getValidUntil());

		return aPromoCodeData;
	}

	private BCcPromoCodeEO handlePromoCodeData(
			BCcPromoCodeData aPromoCodeData,
			BCcPromoCodeEO aPromoCodeEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcUserEO aUserEO,
			Date aCurrentDate) {

		String promoCodeGroupName = aPromoCodeData.getPromoCodeGroupName();

		BCcPromoCodeGroupEO promoCodeGroupEO = null;
		if (promoCodeGroupName != null) {
			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
			promoCodeGroupEO = protocolDAO.findPromoCodeGroup(promoCodeGroupName);
		}

		aPromoCodeEO.setMarketMandant(aMarketMandantEO);
		aPromoCodeEO.setPromoCode(aPromoCodeData.getPromoCode());
		aPromoCodeEO.setPromoCodeName(aPromoCodeData.getPromoCodeName());
		aPromoCodeEO.setPromoCodeGroup(promoCodeGroupEO);
		aPromoCodeEO.setOriginType(aPromoCodeData.getOriginType());
		aPromoCodeEO.setValidSince(BCsCommonUtils.normalizeValidSince(aPromoCodeData.getValidSince()));
		aPromoCodeEO.setValidUntil(BCsCommonUtils.normalizeValidUntil(aPromoCodeData.getValidUntil()));

		aPromoCodeEO.setCreatedBy(aUserEO);
		aPromoCodeEO.setCreatedAt(aCurrentDate);
		aPromoCodeEO.setChangedBy(aUserEO);
		aPromoCodeEO.setChangedAt(aCurrentDate);

		return aPromoCodeEO;
	}

	private BCcPromoCodeGroupData fillPromoCodeGroupData(
			BCcPromoCodeGroupData aPromoCodeGroupData,
			BCcPromoCodeGroupEO aPromoCodeGroupEO) {

		aPromoCodeGroupData.setPromoCodeGroupName(aPromoCodeGroupEO.getPromoCodeGroupName());
		aPromoCodeGroupData.setActive(aPromoCodeGroupEO.isActive());

		return aPromoCodeGroupData;
	}

	private BCcPromoCodeGroupEO handlePromoCodeGroupData(
			BCcPromoCodeGroupData aPromoCodeGroupData,
			BCcPromoCodeGroupEO aPromoCodeGroupEO,
			BCcUserEO aUserEO,
			Date aCurrentDate) {

		aPromoCodeGroupEO.setPromoCodeGroupName(aPromoCodeGroupData.getPromoCodeGroupName());
		aPromoCodeGroupEO.setActive(aPromoCodeGroupData.getActive());
		aPromoCodeGroupEO.setCreatedBy(aUserEO);
		aPromoCodeGroupEO.setCreatedAt(aCurrentDate);
		aPromoCodeGroupEO.setChangedBy(aUserEO);
		aPromoCodeGroupEO.setChangedAt(aCurrentDate);
		return aPromoCodeGroupEO;
	}

	private BCcCarModelData fillCarModelData(BCcCarModelData aCarModelData, BCcCarModelEO aCarModelEO) {

		aCarModelData.setCarModelCode(aCarModelEO.getCarModelCode());
		aCarModelData.setCarModelType(aCarModelEO.getCarModelType());
		aCarModelData.setCarModelName(aCarModelEO.getCarModelName());
		aCarModelData.setCarModelDescription(aCarModelEO.getCarModelDescription());
		aCarModelData.setSpecificCarModel(aCarModelEO.isSpecificCarModel());
		aCarModelData.setActive(aCarModelEO.isActive());
		aCarModelData.setYear(aCarModelEO.getYear());
		aCarModelData.setSignificant(aCarModelEO.getSignificant());
		aCarModelData.setCarModelVersionCode(aCarModelEO.getCarModelVersionCode());
		aCarModelData.setOriginType(aCarModelEO.getOriginType());
		aCarModelData.setFullCarModelVersionCode(aCarModelEO.getFullCarModelVersionCode());
		aCarModelData.setUpdateEnabled(aCarModelEO.isUpdateEnabled());
		aCarModelData.setState(aCarModelEO.getState());

		return aCarModelData;
	}

	private BCcCarModelEO handleCarModelData(
			BCcCarModelData aCarModelData,
			BCcCarModelEO aCarModelEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcUserEO aUserEO,
			Date aCurrentDate) {

		aCarModelEO.setMarketMandant(aMarketMandantEO);
		aCarModelEO.setCarModelCode(aCarModelData.getCarModelCode());
		aCarModelEO.setCarModelType(aCarModelData.getCarModelType());
		/* HPTASK roman.kunovsky 10.01.2023 11:06  car model definition type */
		aCarModelEO.setCarModelDefinitionType(BCnCarModelDefinitionType.resolveCarModelDefinitionType(aMarketMandantEO.getMandant().getMandant()));
		aCarModelEO.setCarModelName(aCarModelData.getCarModelName());
		aCarModelEO.setCarModelDescription(aCarModelData.getCarModelDescription());
		aCarModelEO.setSpecificCarModel(aCarModelData.getSpecificCarModel());
		aCarModelEO.setActive(aCarModelData.getActive());
		aCarModelEO.setYear(aCarModelData.getYear());
		aCarModelEO.setSignificant(aCarModelData.getSignificant());
		aCarModelEO.setCarModelVersionCode(aCarModelData.getCarModelVersionCode());
		aCarModelEO.setOriginType(aCarModelData.getOriginType());
		aCarModelEO.setFullCarModelVersionCode(aCarModelData.getFullCarModelVersionCode());
		aCarModelEO.setUpdateEnabled(aCarModelData.getUpdateEnabled());
		aCarModelEO.setState(aCarModelData.getState());

		aCarModelEO.setCreatedBy(aUserEO);
		aCarModelEO.setCreatedAt(aCurrentDate);
		aCarModelEO.setChangedBy(aUserEO);
		aCarModelEO.setChangedAt(aCurrentDate);

		return aCarModelEO;
	}

	private BCcCarModelAttributeData fillCarModelAttributeData(
			BCcCarModelAttributeData aCarModelData,
			BCcCarModelAttributeEO aCarModelAttributeEO) {

		aCarModelData.setCarModelCode(aCarModelAttributeEO.getCarModel().getCarModelCode());
		aCarModelData.setAttributeType(aCarModelAttributeEO.getAttributeType());
		aCarModelData.setIncluded(aCarModelAttributeEO.isIncluded());
		aCarModelData.setValue(aCarModelAttributeEO.getValue());

		return aCarModelData;
	}

	private BCcCarModelAttributeEO handleCarModelAttributeData(
			BCcCarModelAttributeData aCarModelAttributeData,
			BCcCarModelAttributeEO aCarModelAttributeEO,
			BCcMarketMandantEO aMarketMandantEO,
			Map<String, BCcCarModelEO> aCachedCarModelMap) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcCarModelEO carModelEO = aCachedCarModelMap.get(aCarModelAttributeData.getCarModelCode());
		if (carModelEO == null) {

			carModelEO = carModelDAO.findCarModelByCode(
					aMarketMandantEO.getMarketMandantId(),
					aCarModelAttributeData.getCarModelCode());

			if (carModelEO == null) {
				throw new IllegalStateException(
						"The car model [" + aCarModelAttributeData.getCarModelCode() + "] was not found!");
			}
			else {
				aCachedCarModelMap.put(aCarModelAttributeData.getCarModelCode(), carModelEO);
			}
		}

		aCarModelAttributeEO.setCarModel(carModelEO);
		aCarModelAttributeEO.setAttributeType(aCarModelAttributeData.getAttributeType());
		aCarModelAttributeEO.setIncluded(aCarModelAttributeData.getIncluded());
		aCarModelAttributeEO.setValue(aCarModelAttributeData.getValue());

		return aCarModelAttributeEO;
	}

	private BCcCarModelSetItemData fillCarModelSetItemData(
			BCcCarModelSetItemData aCarModelSetItemData,
			BCcCarModelSetItemEO aCarModelSetItemEO) {

		aCarModelSetItemData.setCarModelCode(aCarModelSetItemEO.getCarModel().getCarModelCode());
		aCarModelSetItemData.setCarModelSetCode(aCarModelSetItemEO.getCarModelSet().getCarModelSetCode());
		aCarModelSetItemData.setSortOrder(aCarModelSetItemEO.getSortOrder());

		return aCarModelSetItemData;
	}

	private BCcCarModelSetItemEO handleCarModelSetItemData(
			BCcCarModelSetItemData aCarModelSetItemData,
			BCcCarModelSetItemEO aCarModelSetItemEO,
			BCcMarketMandantEO aMarketMandantEO,
			Map<String, BCcCarModelSetEO> aCachedCarModelSetMap) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcCarModelSetEO carModelSetEO = aCachedCarModelSetMap.get(aCarModelSetItemData.getCarModelSetCode());
		if (carModelSetEO == null) {

			carModelSetEO = carModelDAO.findCarModelSet(
					aMarketMandantEO.getMarketMandantId(),
					aCarModelSetItemData.getCarModelSetCode());
			aCachedCarModelSetMap.put(aCarModelSetItemData.getCarModelSetCode(), carModelSetEO);
		}

		BCcCarModelEO carModelEO = carModelDAO.findCarModelByCode(
				aMarketMandantEO.getMarketMandantId(),
				aCarModelSetItemData.getCarModelCode());

		if (carModelEO == null) {
			throw new IllegalStateException(
					"The car model [" + aCarModelSetItemData.getCarModelCode() + "] was not found!");
		}

		aCarModelSetItemEO.setCarModel(carModelEO);
		aCarModelSetItemEO.setCarModelSet(carModelSetEO);
		aCarModelSetItemEO.setSortOrder(aCarModelSetItemData.getSortOrder());

		return aCarModelSetItemEO;
	}

	private BCcCarModelSetData fillCarModelSetData(
			BCcCarModelSetData aCarModelSetData,
			BCcCarModelSetEO aCarModelSetEO) {

		aCarModelSetData.setCarModelSetName(aCarModelSetEO.getCarModelSetName());
		aCarModelSetData.setCarModelSetType(aCarModelSetEO.getCarModelSetType());
		aCarModelSetData.setCarModelSetDescription(aCarModelSetEO.getCarModelSetDescription());
		aCarModelSetData.setCarModelSetCode(aCarModelSetEO.getCarModelSetCode());
		aCarModelSetData.setAvailableForDealers(aCarModelSetEO.isAvailableForDealers());
		aCarModelSetData.setActive(aCarModelSetEO.isActive());
		aCarModelSetData.setOriginType(aCarModelSetEO.getOriginType());
		aCarModelSetData.setYear(aCarModelSetEO.getYear());

		return aCarModelSetData;
	}

	private BCcCarModelSetEO handleCarModelSetData(
			BCcCarModelSetData aCarModelSetData,
			BCcCarModelSetEO aCarModelSetEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcUserEO aUserEO,
			Date aCurrentDate) {

		aCarModelSetEO.setMarketMandant(aMarketMandantEO);
		aCarModelSetEO.setCarModelSetName(aCarModelSetData.getCarModelSetName());
		aCarModelSetEO.setCarModelSetType(aCarModelSetData.getCarModelSetType());
		aCarModelSetEO.setCarModelSetDescription(aCarModelSetData.getCarModelSetDescription());
		aCarModelSetEO.setCarModelSetCode(aCarModelSetData.getCarModelSetCode());
		aCarModelSetEO.setAvailableForDealers(aCarModelSetData.getAvailableForDealers());
		aCarModelSetEO.setActive(aCarModelSetData.getActive());
		aCarModelSetEO.setOriginType(aCarModelSetData.getOriginType());
		aCarModelSetEO.setYear(aCarModelSetData.getYear());

		aCarModelSetEO.setCreatedBy(aUserEO);
		aCarModelSetEO.setCreatedAt(aCurrentDate);
		aCarModelSetEO.setChangedBy(aUserEO);
		aCarModelSetEO.setChangedAt(aCurrentDate);

		return aCarModelSetEO;
	}

	private BCcProtocolTypeData fillProtocolTypeData(BCcProtocolTypeData aProtocolTypeData, BCcProtocolTypeEO aProtocolTypeEO) {

		aProtocolTypeData.setProtocolBonusType(aProtocolTypeEO.getProtocolBonusType());
		aProtocolTypeData.setProtocolBuybackType(aProtocolTypeEO.getProtocolBuybackType());
		aProtocolTypeData.setProtocolSalesType(aProtocolTypeEO.getProtocolSalesType());
		aProtocolTypeData.setProtocolTypeCode(aProtocolTypeEO.getProtocolTypeCode());
		aProtocolTypeData.setProtocolTypeName(aProtocolTypeEO.getProtocolTypeName());
		aProtocolTypeData.setProtocolLevel(aProtocolTypeEO.getProtocolLevel());
		aProtocolTypeData.setProtocolCreationStrategy(aProtocolTypeEO.getProtocolCreationStrategy());
		aProtocolTypeData.setOriginType(aProtocolTypeEO.getOriginType());
		aProtocolTypeData.setCarCountRequired(aProtocolTypeEO.isCarCountRequired());
		aProtocolTypeData.setCarModelSetType(aProtocolTypeEO.getCarModelSetType());
		aProtocolTypeData.setCustomCarModelSupported(aProtocolTypeEO.isCustomCarModelSupported());
		aProtocolTypeData.setImportedCarModelSupported(aProtocolTypeEO.isImportedCarModelSupported());
		aProtocolTypeData.setActive(aProtocolTypeEO.isActive());

		return aProtocolTypeData;
	}

	private BCcProtocolTypeEO handleProtocolTypeData(
			BCcProtocolTypeData aProtocolTypeData,
			BCcProtocolTypeEO aProtocolTypeEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcUserEO aUserEO,
			Date aCurrentDate) {

		aProtocolTypeEO.setMarketMandant(aMarketMandantEO);
		aProtocolTypeEO.setProtocolBonusType(aProtocolTypeData.getProtocolBonusType());
		aProtocolTypeEO.setProtocolBuybackType(aProtocolTypeData.getProtocolBuybackType());
		aProtocolTypeEO.setProtocolSalesType(aProtocolTypeData.getProtocolSalesType());
		aProtocolTypeEO.setProtocolTypeCode(aProtocolTypeData.getProtocolTypeCode());
		aProtocolTypeEO.setProtocolTypeName(aProtocolTypeData.getProtocolTypeName());
		aProtocolTypeEO.setProtocolLevel(aProtocolTypeData.getProtocolLevel());
		aProtocolTypeEO.setProtocolCreationStrategy(aProtocolTypeData.getProtocolCreationStrategy());
		aProtocolTypeEO.setOriginType(aProtocolTypeData.getOriginType());
		aProtocolTypeEO.setCarCountRequired(aProtocolTypeData.getCarCountRequired());
		aProtocolTypeEO.setCarModelSetType(aProtocolTypeData.getCarModelSetType());
		aProtocolTypeEO.setCustomCarModelSupported(aProtocolTypeData.getCustomCarModelSupported());
		aProtocolTypeEO.setImportedCarModelSupported(aProtocolTypeData.getImportedCarModelSupported());
		aProtocolTypeEO.setActive(aProtocolTypeData.getActive());

		aProtocolTypeEO.setCreatedBy(aUserEO);
		aProtocolTypeEO.setCreatedAt(aCurrentDate);
		aProtocolTypeEO.setChangedBy(aUserEO);
		aProtocolTypeEO.setChangedAt(aCurrentDate);

		return aProtocolTypeEO;
	}

	private BCcProtocolBaseConditionData fillProtocolBaseConditionData(
			BCcProtocolBaseConditionData aProtocolBaseConditionData,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {

		BCcCarModelSetEO carModelSetEO = aProtocolBaseConditionEO.getCarModelSet();

		aProtocolBaseConditionData.setProtocolBaseConditionCode(aProtocolBaseConditionEO.getProtocolBaseConditionCode());
		aProtocolBaseConditionData.setProtocolBaseConditionName(aProtocolBaseConditionEO.getProtocolBaseConditionName());
		aProtocolBaseConditionData.setProtocolTypeCode(aProtocolBaseConditionEO.getProtocolType().getProtocolTypeCode());
		aProtocolBaseConditionData.setCarModelSetCode(carModelSetEO != null ? carModelSetEO.getCarModelSetCode() : null);
		aProtocolBaseConditionData.setState(aProtocolBaseConditionEO.getState());
		aProtocolBaseConditionData.setOriginType(aProtocolBaseConditionEO.getOriginType());
		aProtocolBaseConditionData.setValidSince(aProtocolBaseConditionEO.getValidSince());
		aProtocolBaseConditionData.setValidUntil(aProtocolBaseConditionEO.getValidUntil());

		BCcDocumentEO documentEO = aProtocolBaseConditionEO.getDocument();
		if (documentEO != null) {
			BCcResourceDataEO resourceDataEO = documentEO.getResourceData();

			aProtocolBaseConditionData.setDocumentName(documentEO.getDocumentName());
			aProtocolBaseConditionData.setDocumentComment(documentEO.getDocumentComment());
			aProtocolBaseConditionData.setDocumentFileName(documentEO.getFileName());

			if (resourceDataEO != null && resourceDataEO.getBinaryData() != null) {
				byte[] binaryData = BCsCommonDaoUtils.decodeResourceBinaryData(resourceDataEO);
				aProtocolBaseConditionData.setDocumentData(Base64.getEncoder().encodeToString(binaryData));
			}
			else {
				aProtocolBaseConditionData.setDocumentData(null);
			}
		}
		else {
			aProtocolBaseConditionData.setDocumentName(null);
			aProtocolBaseConditionData.setDocumentComment(null);
			aProtocolBaseConditionData.setDocumentFileName(null);
			aProtocolBaseConditionData.setDocumentData(null);
		}

		return aProtocolBaseConditionData;
	}

	private BCcProtocolBaseConditionEO handleProtocolBaseConditionData(
			BCcProtocolBaseConditionData aProtocolBaseConditionData,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcUserEO aUserEO,
			Date aCurrentDate) {

		BCcCarModelSetEO carModelSetEO = null;
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolTypeEO protocolTypeEO = null;
		if (aProtocolBaseConditionData.getProtocolTypeCode() != null) {
			protocolTypeEO = protocolDAO.findProtocolType(
					aMarketMandantEO.getMarketMandantId(),
					aProtocolBaseConditionData.getProtocolTypeCode());
		}

		if (aProtocolBaseConditionData.getCarModelSetCode() != null) {
			carModelSetEO = carModelDAO.findCarModelSet(aMarketMandantEO.getMarketMandantId(), aProtocolBaseConditionData.getCarModelSetCode());
		}

		BCcDocumentEO documentEO = null;
		if (aProtocolBaseConditionData.getDocumentData() != null) {

			byte[] data = null;
			if (aProtocolBaseConditionData.getDocumentData() != null) {
				data = Base64.getDecoder().decode(aProtocolBaseConditionData.getDocumentData());
			}

			BCigdDocumentOTO newDoc = new BCcgdDocumentOTO();
			newDoc.setDocumentData(data);
			newDoc.setDocumentExtension(aProtocolBaseConditionData.getDocumentFileName());
			newDoc.setDocumentName(aProtocolBaseConditionData.getDocumentName());

			documentEO = BCsResourceUtils.insertDocument(getDaoManager(), newDoc, false);
		}

		aProtocolBaseConditionEO.setProtocolBaseConditionCode(aProtocolBaseConditionData.getProtocolBaseConditionCode());
		aProtocolBaseConditionEO.setProtocolBaseConditionName(aProtocolBaseConditionData.getProtocolBaseConditionName());
		aProtocolBaseConditionEO.setProtocolType(protocolTypeEO);
		aProtocolBaseConditionEO.setCarModelSet(carModelSetEO);
		aProtocolBaseConditionEO.setOriginType(aProtocolBaseConditionData.getOriginType());
		aProtocolBaseConditionEO.setState(aProtocolBaseConditionData.getState());
		aProtocolBaseConditionEO.setValidSince(BCsCommonUtils.normalizeValidSince(aProtocolBaseConditionData.getValidSince()));
		aProtocolBaseConditionEO.setValidUntil(BCsCommonUtils.normalizeValidUntil(aProtocolBaseConditionData.getValidUntil()));
		aProtocolBaseConditionEO.setDocument(documentEO);
		aProtocolBaseConditionEO.setDefaultDiscountType(aProtocolBaseConditionData.getDefaultDiscountType());
		aProtocolBaseConditionEO.setTcoUsageType(BCnProtocolBaseConditionTcoUsageType.PROTOCOL_BASE_CONDITION);
		aProtocolBaseConditionEO.setCcbUsageType(BCnProtocolBaseConditionCcbUsageType.SHARED);

		aProtocolBaseConditionEO.setCreatedBy(aUserEO);
		aProtocolBaseConditionEO.setCreatedAt(aCurrentDate);
		aProtocolBaseConditionEO.setChangedBy(aUserEO);
		aProtocolBaseConditionEO.setChangedAt(aCurrentDate);

		return aProtocolBaseConditionEO;
	}

	private BCcProtocolBaseConditionCarModelData fillProtocolBaseConditionCarModelData(
			BCcProtocolBaseConditionCarModelData aProtocolBaseConditionCarModelData,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO) {

		aProtocolBaseConditionCarModelData.setProtocolBaseConditionCode(aProtocolBaseConditionCarModelEO.getProtocolBaseCondition().getProtocolBaseConditionCode());
		aProtocolBaseConditionCarModelData.setCarModelCode(aProtocolBaseConditionCarModelEO.getCarModel().getCarModelCode());
		aProtocolBaseConditionCarModelData.setActionCode(null);
		aProtocolBaseConditionCarModelData.setActive(aProtocolBaseConditionCarModelEO.isActive());
		aProtocolBaseConditionCarModelData.setSortOrder(aProtocolBaseConditionCarModelEO.getSortOrder());
		aProtocolBaseConditionCarModelData.setDiscount(aProtocolBaseConditionCarModelEO.getDefaultDiscount());
		aProtocolBaseConditionCarModelData.setDealerRestMargin(aProtocolBaseConditionCarModelEO.getDefaultDealerRestMargin());
		aProtocolBaseConditionCarModelData.setDealerRestMarginAmount(aProtocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount());

		return aProtocolBaseConditionCarModelData;
	}

	private BCcProtocolBaseConditionCarModelEO handleProtocolBaseConditionCarModelData(
			BCcProtocolBaseConditionCarModelData aProtocolBaseConditionCarModelData,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcMarketMandantEO aMarketMandantEO,
			Map<String, BCcProtocolBaseConditionEO> aCachedProtocolBaseConditionMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcCarModelEO carModelEO = carModelDAO.findCarModelByCode(
				aMarketMandantEO.getMarketMandantId(),
				aProtocolBaseConditionCarModelData.getCarModelCode());

		if (carModelEO == null) {
			throw new IllegalStateException(
					"The car model [" + aProtocolBaseConditionCarModelData.getCarModelCode() + "] was not found!");
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aCachedProtocolBaseConditionMap.get(aProtocolBaseConditionCarModelData.getProtocolBaseConditionCode());
		if (protocolBaseConditionEO == null) {

			protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
					aMarketMandantEO.getMarketMandantId(),
					aProtocolBaseConditionCarModelData.getProtocolBaseConditionCode());
			aCachedProtocolBaseConditionMap.put(aProtocolBaseConditionCarModelData.getProtocolBaseConditionCode(), protocolBaseConditionEO);

		}

		aProtocolBaseConditionCarModelEO.setProtocolBaseCondition(protocolBaseConditionEO);
		aProtocolBaseConditionCarModelEO.setCarModel(carModelEO);
		aProtocolBaseConditionCarModelEO.setActive(aProtocolBaseConditionCarModelData.getActive());
		aProtocolBaseConditionCarModelEO.setSortOrder(aProtocolBaseConditionCarModelData.getSortOrder());
		aProtocolBaseConditionCarModelEO.setDefaultDiscount(aProtocolBaseConditionCarModelData.getDiscount());
		aProtocolBaseConditionCarModelEO.setDefaultDealerRestMargin(aProtocolBaseConditionCarModelData.getDealerRestMargin());
		aProtocolBaseConditionCarModelEO.setDefaultDealerRestMarginAmount(aProtocolBaseConditionCarModelData.getDealerRestMarginAmount());

		return aProtocolBaseConditionCarModelEO;
	}

	private BCcProtocolBaseConditionPromoCodeData fillProtocolBaseConditionPromoCodeData(
			BCcProtocolBaseConditionPromoCodeData aProtocolBaseConditionPromoCodeData,
			BCcProtocolBaseConditionPromoCodeEO aProtocolBaseConditionPromoCodeEO) {

		aProtocolBaseConditionPromoCodeData.setProtocolBaseConditionCode(aProtocolBaseConditionPromoCodeEO.getProtocolBaseCondition().getProtocolBaseConditionCode());
		aProtocolBaseConditionPromoCodeData.setPromoCode(aProtocolBaseConditionPromoCodeEO.getPromoCode().getPromoCode());
		aProtocolBaseConditionPromoCodeData.setDefault(aProtocolBaseConditionPromoCodeEO.isDefault());

		return aProtocolBaseConditionPromoCodeData;
	}

	private BCcProtocolBaseConditionPromoCodeEO handleProtocolBaseConditionPromoCodeData(
			BCcProtocolBaseConditionPromoCodeData aProtocolBaseConditionPromoCodeData,
			BCcProtocolBaseConditionPromoCodeEO aProtocolBaseConditionPromoCodeEO,
			BCcMarketMandantEO aMarketMandantEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
				aMarketMandantEO.getMarketMandantId(),
				aProtocolBaseConditionPromoCodeData.getProtocolBaseConditionCode());
		BCcPromoCodeEO promoCodeEO = protocolDAO.findPromoCode(
				aMarketMandantEO.getMarketMandantId(),
				aProtocolBaseConditionPromoCodeData.getPromoCode(),
				protocolBaseConditionEO.getValidSince());
		if (promoCodeEO == null) {
			promoCodeEO = protocolDAO.findPromoCode(
					aMarketMandantEO.getMarketMandantId(),
					aProtocolBaseConditionPromoCodeData.getPromoCode(),
					protocolBaseConditionEO.getValidUntil());
		}

		aProtocolBaseConditionPromoCodeEO.setProtocolBaseCondition(protocolBaseConditionEO);
		aProtocolBaseConditionPromoCodeEO.setPromoCode(promoCodeEO);
		aProtocolBaseConditionPromoCodeEO.setDefault(aProtocolBaseConditionPromoCodeData.getDefault());

		return aProtocolBaseConditionPromoCodeEO;
	}

	private BCcCarModelNumberSequenceData fillCarModelNumberSequenceData(
			BCcCarModelNumberSequenceData aCarModelNumberSequenceData,
			BCcCarModelNumberSequenceEO aCarModelNumberSequenceEO) {

		aCarModelNumberSequenceData.setNextCarModelNumber(aCarModelNumberSequenceEO.getNextCarModelNumber());
		aCarModelNumberSequenceData.setNextCarModelSetNumber(aCarModelNumberSequenceEO.getNextCarModelSetNumber());
		aCarModelNumberSequenceData.setCarModelType(aCarModelNumberSequenceEO.getCarModelType());
		aCarModelNumberSequenceData.setYear(aCarModelNumberSequenceEO.getYear());

		return aCarModelNumberSequenceData;
	}

	private BCcCarModelNumberSequenceEO handleCarModelNumberSequenceData(
			BCcCarModelNumberSequenceData aCarModelNumberSequenceData,
			BCcMarketMandantEO aMarketMandantEO) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcCarModelNumberSequenceEO carModelNumberSequenceEO = carModelDAO.findOrCreateCarModelNumberSequence(
				aMarketMandantEO.getMarketMandantId(),
				aCarModelNumberSequenceData.getCarModelType(),
				aCarModelNumberSequenceData.getYear());

		carModelNumberSequenceEO.setNextCarModelNumber(aCarModelNumberSequenceData.getNextCarModelNumber());
		carModelNumberSequenceEO.setNextCarModelSetNumber(aCarModelNumberSequenceData.getNextCarModelSetNumber());

		return carModelNumberSequenceEO;
	}

	private BCcProtocolNumberSequenceData fillProtocolNumberSequenceData(
			BCcProtocolNumberSequenceData aProtocolNumberSequenceData,
			BCcProtocolNumberSequenceEO aProtocolNumberSequenceEO) {

		aProtocolNumberSequenceData.setYear(aProtocolNumberSequenceEO.getYear());
		aProtocolNumberSequenceData.setNextProtocolNumber(aProtocolNumberSequenceEO.getNextProtocolNumber());
		aProtocolNumberSequenceData.setNextProtocolBaseConditionNumber(aProtocolNumberSequenceEO.getNextProtocolBaseConditionNumber());
		aProtocolNumberSequenceData.setNextProtocolTypeNumber(aProtocolNumberSequenceEO.getNextProtocolTypeNumber());
		aProtocolNumberSequenceData.setNextProtocolRequestNumber(aProtocolNumberSequenceEO.getNextProtocolRequestNumber());
		aProtocolNumberSequenceData.setNextProtocolCarModelNumber(aProtocolNumberSequenceEO.getNextProtocolCarModelNumber());
		aProtocolNumberSequenceData.setNextProtocolRequestCarModelNumber(aProtocolNumberSequenceEO.getNextProtocolRequestCarModelNumber());

		return aProtocolNumberSequenceData;
	}

	private BCcProtocolNumberSequenceEO handleProtocolNumberSequenceData(
			BCcProtocolNumberSequenceData aProtocolNumberSequenceData,
			BCcMarketMandantEO aMarketMandantEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolNumberSequenceEO protocolNumberSequenceEO = protocolDAO.findOrCreateProtocolNumberSequence(
				aMarketMandantEO.getMarketMandantId(),
				aProtocolNumberSequenceData.getYear());

		protocolNumberSequenceEO.setNextProtocolBaseConditionNumber(aProtocolNumberSequenceData.getNextProtocolBaseConditionNumber());
		protocolNumberSequenceEO.setNextProtocolTypeNumber(aProtocolNumberSequenceData.getNextProtocolTypeNumber());

		return protocolNumberSequenceEO;
	}
}
