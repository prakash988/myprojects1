package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.Charset;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.common.resmng.io.BCiTemporaryFileManager;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvFixedLengthWriter;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.data.BCcEssorBonusPayment;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.data.BCiEssorBonusPayment;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusLevelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusSaleEvaluationEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusPaymentLogEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalEssorExportProvider}
 * </p>
 * <p>
 * Description: External Essor Export Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 01.04.2022 15:07
 */
@Component
public class BCcExternalEssorExportProvider extends BCcExternalCommonExportProvider implements BCiExternalEssorExportProvider {

	@Override
	public void exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemLogId,
			List<BCcDataId> aBonusPaymentIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);

		BCiCsvSerializer<BCiEssorBonusPayment> csvSerializer = createCsvSerializer();
		BCiTemporaryFileManager temporaryFileManager = createTemporaryFileManager(
				"essor" + new BCcEntityDependentDataId(aSessionUser.getUserId()).getDataIdValue() + new Date().getTime(),
				null,
				null);

		File tempFile;
		try {
			tempFile = temporaryFileManager.createTemporaryFile();
		}
		catch (IOException aException) {
			throw new RuntimeException("Essor export failed!", aException);
		}

		Map<BCcDataId, BCcExternalSystemConfigurationEO> externalSystemConfigurationMap = new HashMap<>();
		try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(tempFile))) {
			csvSerializer.serializeDataSource(bos, aBonusPaymentIdList, aBonusPaymentId -> processBonusPayments(
					aSessionUser,
					externalSystemLogEO,
					aBonusPaymentId,
					externalSystemConfigurationMap));
		}
		catch (Throwable aException) {
			throw new RuntimeException("Essor export failed!", aException);
		}

		updateExternalSystemExportLog(aExternalSystemLogId, tempFile, aBonusPaymentIdList.size(), "csv");
	}

	private List<BCiEssorBonusPayment> processBonusPayments(
			BCiSessionUser aSessionUser,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCcDataId aBonusPaymentId,
			Map<BCcDataId, BCcExternalSystemConfigurationEO> aExternalSystemConfigurationMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcExternalSystemEO externalSystemEO = aExternalSystemLogEO.getExternalSystem();

		List<BCiEssorBonusPayment> essorBonusPaymentList = new ArrayList<>();
		BCcBonusPaymentEO bonusPaymentEO = bonusDAO.getBonusPayment(aBonusPaymentId, LockMode.PESSIMISTIC_WRITE);
		BCcBonusEO bonusEO = bonusPaymentEO.getBonus();

		BCcExternalBonusPaymentEO externalBonusPaymentEO = bonusPaymentEO.getExternalBonusPaymentCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getExternalSystem(), externalSystemEO)).
				findAny()
				.orElse(null);
		if (externalBonusPaymentEO != null && externalBonusPaymentEO.getLastExternalExportLog() != null) {
			return Collections.emptyList();
		}

		BCcExternalSystemConfigurationEO externalSystemConfigurationEO = aExternalSystemConfigurationMap.computeIfAbsent(
				bonusEO.getMarketMandantId(),
				aMarketMandantId -> externalSystemDAO.findExternalSystemConfiguration(externalSystemEO.getExternalSystemId(), aMarketMandantId));
		if (!externalSystemConfigurationEO.isExportSupported()) {
			return Collections.emptyList();
		}

		BCiEssorBonusPayment essorBonusPayment = convertBonusPayment(
				bonusPaymentEO,
				externalSystemConfigurationEO,
				false);
		essorBonusPaymentList.add(essorBonusPayment);
		if (BCnBonusCalculationType.SOLD_PRICE_PERCENTAGE.equals(bonusEO.getBonusCalculationType())) {
			BCiEssorBonusPayment remiseClientEssorBonusPayment = convertBonusPayment(
					bonusPaymentEO,
					externalSystemConfigurationEO,
					true);
			essorBonusPaymentList.add(remiseClientEssorBonusPayment);
		}

		if (externalBonusPaymentEO == null) {
			externalBonusPaymentEO = new BCcExternalBonusPaymentEO();
			externalBonusPaymentEO.setBonusPayment(bonusPaymentEO);
			externalBonusPaymentEO.setExternalSystem(externalSystemEO);
			externalBonusPaymentEO.setLastExternalExportLog(null);
			externalBonusPaymentEO.setExportRequired(false);
			externalBonusPaymentEO.setMarketMandant(bonusEO.getMarketMandant());

			externalBonusPaymentEO = bonusDAO.insertExternalBonusPayment(externalBonusPaymentEO);
		}

		BCcExternalBonusPaymentLogEO externalBonusPaymentLogEO = new BCcExternalBonusPaymentLogEO();
		externalBonusPaymentLogEO.setExternalBonusPayment(externalBonusPaymentEO);
		externalBonusPaymentLogEO.setExternalSystemLog(aExternalSystemLogEO);

		externalBonusPaymentLogEO = bonusDAO.insertExternalBonusPaymentLog(externalBonusPaymentLogEO);
		externalBonusPaymentEO.setLastExternalExportLog(externalBonusPaymentLogEO);

		return essorBonusPaymentList;
	}

	private BCiEssorBonusPayment convertBonusPayment(
			BCcBonusPaymentEO aBonusPaymentEO,
			BCcExternalSystemConfigurationEO aExternalSystemConfigurationEO,
			boolean aIsCorrection) {

		BCcBonusEO bonusEO = aBonusPaymentEO.getBonus();
		BCcBonusSaleEvaluationEO bonusSaleEvaluationEO = aBonusPaymentEO.getBonusSaleEvaluation();
		BCcSaleEO saleEO = bonusSaleEvaluationEO.getSale();
		String vin = saleEO.getVin();

		String rrdiCode = bonusEO.getBonusCustomerCollection().stream()
				.filter(BCcBonusCustomerEO::isBonusRecipient)
				.findAny()
				.orElseThrow(() -> new IllegalStateException(
						"The bonus with ID: [" + bonusEO.getBonusId() + "] has no recipient"))
				.getCustomer()
				.getCustomerRrdiNumberCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant(), bonusEO.getMarketMandant()))
				.filter(BCcCustomerRrdiNumberEO::isActive)
				.map(BCcCustomerRrdiNumberEO::getRrdiNumber)
				.findFirst()
				.map(e -> e.substring(0, e.length() - 1))
				.orElse(null);

		String operationCode = resolveOperationCode(aBonusPaymentEO, aIsCorrection);
		String comment = resolveComment(aBonusPaymentEO);

		BigDecimal cataloguePriceBonusInPercentage = null;
		BigDecimal bonusAmount = null;
		BigDecimal remiseClient = null;
		switch (bonusEO.getBonusCalculationType()) {
		case AMOUNT_PER_CAR:
		case AMOUNT_PER_THRESHOLD:
			bonusAmount = aBonusPaymentEO.getBonusLevel().getBonusValue();
			break;
		case PRICE_PERCENTAGE:
			cataloguePriceBonusInPercentage = aBonusPaymentEO.getBonusLevel().getBonusValue();
			break;
		case SOLD_PRICE_PERCENTAGE:
			if (aIsCorrection) {
				remiseClient = BigDecimal.ZERO.subtract(aBonusPaymentEO.getBonusLevel().getBonusValue());
			}
			else {
				cataloguePriceBonusInPercentage = aBonusPaymentEO.getBonusLevel().getBonusValue();
			}
			break;
		default:
			throw new IllegalStateException("Unexpected value: " + bonusEO.getBonusCalculationType());
		}

		BCcUserEO userEO = aBonusPaymentEO.getPaidBy();

		BCcEssorBonusPayment essorBonusPayment = new BCcEssorBonusPayment();
		essorBonusPayment.setMarketCode(aExternalSystemConfigurationEO.getExternalMarketCode());
		essorBonusPayment.setMandantCode(aExternalSystemConfigurationEO.getExternalMandantCode());
		essorBonusPayment.setDataTypeCode("EFPU");
		essorBonusPayment.setVin(vin);
		essorBonusPayment.setCustomerRecipientRrdi(rrdiCode);
		essorBonusPayment.setAgent(null);
		essorBonusPayment.setType("1");
		essorBonusPayment.setOperation(operationCode);
		essorBonusPayment.setCataloguePriceBonusInPercentage(cataloguePriceBonusInPercentage);
		essorBonusPayment.setSubisidiaryPrice(null);
		essorBonusPayment.setBonusAmount(bonusAmount);
		essorBonusPayment.setRemiseClient(remiseClient);
		essorBonusPayment.setMotif(null);
		essorBonusPayment.setComment(comment);
		essorBonusPayment.setUserIdent(userEO != null ? StringUtils.substring(userEO.getUserIdent(), 0, 8) : null);
		essorBonusPayment.setPrixCatHorsOptions(null);
		essorBonusPayment.setPrixDesOptions(null);
		essorBonusPayment.setFiller(null);
		essorBonusPayment.setDate1erEnvoi(null);

		return essorBonusPayment;
	}

	private BCiCsvSerializer<BCiEssorBonusPayment> createCsvSerializer() {

		BCcCsvAnnotationTranslateMappingStrategy<BCiEssorBonusPayment> strategy = new BCcCsvAnnotationTranslateMappingStrategy<>(
				BCiEssorBonusPayment.class);

		BCiCsvSerializer<BCiEssorBonusPayment> serializer = new BCcCsvSerializer<>(
				strategy,
				BCcCsvFixedLengthWriter.class,
				Charset.defaultCharset());

		serializer.setGenerateHeader(false);
		serializer.setDelimiter(";".charAt(0));
		serializer.setLineBreak(StringUtils.CR + StringUtils.LF);
		serializer.setSkipLastDelimiter(true);

		serializer.registerSerializer(String.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return null;
			}
			return aValue.replace("\n", " ");
		});

		NumberFormat df = DecimalFormat.getInstance();
		df.setMaximumFractionDigits(0);
		df.setGroupingUsed(false);
		df.setRoundingMode(RoundingMode.HALF_UP);

		serializer.registerSerializer(BigDecimal.class, (e, metadata) -> {
			if (e == null) {
				return null;
			}
			int wordLength = Integer.parseInt(metadata[0]);
			return StringUtils.leftPad(df.format(e.multiply(BigDecimal.valueOf(100))), wordLength);
		});

		return serializer;
	}

	private String resolveBonusTypeCode(BCnBonusType aBonusType) {

		switch (aBonusType) {
		case VOLUME:
			return "Vl";
		case RANGE:
			return "Rn";
		case LUMP:
			return "Lm";
		default:
			throw new IllegalStateException("Unexpected value: " + aBonusType);
		}
	}

	private String resolveRecipientTypeCode(BCnBonusRecipientType aBonusRecipientType) {
		switch (aBonusRecipientType) {
		case CUSTOMER:
			return "Cl";
		case LEASER:
			return "Ls";
		case BROKER:
			return "Br";
		default:
			throw new IllegalStateException("Unexpected value: " + aBonusRecipientType);
		}
	}

	private String resolveOperationCode(BCcBonusPaymentEO aBonusPaymentEO, boolean aIsCorrection) {
		BCcBonusEO bonusEO = aBonusPaymentEO.getBonus();
		String bonusTypeCode = resolveBonusTypeCode(bonusEO.getBonusType());
		String bonusRecipientTypeCode = resolveRecipientTypeCode(bonusEO.getBonusRecipientType());

		StringBuilder operationCode = new StringBuilder();
		operationCode.append(bonusTypeCode)
				.append("_")
				.append(bonusRecipientTypeCode);
		if (aIsCorrection) {
			operationCode.append("_")
					.append("M");
		}
		if (BCnBonusPaymentType.DELTA.equals(aBonusPaymentEO.getPaymentType())) {
			int bonusLevelNumber = resolveBonusLevelNumber(aBonusPaymentEO);
			if (bonusLevelNumber > 0) {
				operationCode.append(bonusLevelNumber);
			}
		}
		return operationCode.toString().toUpperCase();
	}

	private int resolveBonusLevelNumber(BCcBonusPaymentEO aBonusPaymentEO) {
		BCcBonusLevelEO bonusLevelEO = aBonusPaymentEO.getBonusLevel();
		BCcBonusEO bonusEO = bonusLevelEO.getBonus();

		List<BCcBonusLevelEO> sortedBonusLevelList = bonusEO.getBonusLevelCollection().stream().sorted(Comparator.comparing(BCcBonusLevelEO::getVolumeFrom)).collect(
				Collectors.toList());

		return sortedBonusLevelList.indexOf(bonusLevelEO);
	}

	private String resolveComment(BCcBonusPaymentEO aBonusPaymentEO) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		SimpleDateFormat timestampFormat = new SimpleDateFormat("yyyyMMdd");

		String paymentScheduleTypeString;
		switch (aBonusPaymentEO.getBonus().getBonusPaymentScheduleType()) {
		case WEEKLY:
			paymentScheduleTypeString = "Day";
			break;
		case MONTHLY:
			paymentScheduleTypeString = "Month";
			break;
		case YEARLY:
			paymentScheduleTypeString = "Year";
			break;
		default:
			throw new IllegalStateException("Unexpected value: " + aBonusPaymentEO.getBonus().getBonusPaymentScheduleType());
		}

		return "Payment Schedule = " + paymentScheduleTypeString + " (" + timestampFormat.format(currentDate) + ")";
	}
}
