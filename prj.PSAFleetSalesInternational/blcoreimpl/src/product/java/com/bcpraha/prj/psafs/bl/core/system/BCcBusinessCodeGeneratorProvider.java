package com.bcpraha.prj.psafs.bl.core.system;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

import javax.annotation.PostConstruct;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.businesscode.BCcSimpleBusinessCodeGenerator;
import com.bcpraha.common.util.businesscode.BCiBusinessCodeGeneratorStrategy;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcSubSubChannelSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserNumberSequenceEO;

/**
 * <p>
 * Title: {@link BCcBusinessCodeGeneratorProvider}
 * </p>
 * <p>
 * Description: Data code generator manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.08.2023 15:05
 */
@Service
public class BCcBusinessCodeGeneratorProvider implements BCiBusinessCodeGeneratorProvider {

	private BCcCarModelBusinessCodeGenerator carModelCodeGenerator;
	private BCcCarModelBusinessCodeGenerator carModelSetCodeGenerator;

	private BCcCustomerBusinessCodeGenerator customerBusinessCodeGenerator;
	private BCcCustomerPaymentTermBusinessCodeGenerator customerPaymentTermApprovalCodeGenerator;

	private BCcProtocolBusinessCodeGenerator protocolCodeGenerator;
	private BCcProtocolBusinessCodeGenerator protocolCarModelCodeGenerator;
	private BCcProtocolBusinessCodeGenerator protocolRequestCodeGenerator;
	private BCcProtocolBusinessCodeGenerator protocolRequestCarModelCodeGenerator;
	private BCcProtocolBusinessCodeGenerator protocolBaseConditionCodeGenerator;
	private BCcProtocolBusinessCodeGenerator protocolTypeCodeGenerator;
	private BCcProtocolBusinessCodeGenerator scoringGroupCodeGenerator;

	private BCcSubSubChannelBusinessCodeGenerator subSubChannelCodeGenerator;

	private BCcBonusBusinessCodeGenerator bonusCodeGenerator;
	private BCcBonusBusinessCodeGenerator bonusCustomerCodeGenerator;
	private BCcBonusBusinessCodeGenerator bonusCarModelCodeGenerator;

	private BCcFinancialApprovalBusinessCodeGenerator financialApprovalCodeGenerator;
	private BCcFinancialApprovalBusinessCodeGenerator financialApprovalAuthorizationCodeGenerator;
	private BCcFinancialApprovalBusinessCodeGenerator financialApprovalTypeCodeGenerator;

	private BCcUserNumberBusinessCodeGenerator userNumberCodeGenerator;

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiBusinessCodeGeneratorStrategy businessCodeGeneratorStrategy;

	@PostConstruct
	protected void initialize() {

		carModelCodeGenerator = createCarModelBusinessCodeGenerator(
				10,
				5,
				BCcCarModelNumberSequenceEO::getNextCarModelNumber,
				BCcCarModelNumberSequenceEO::setNextCarModelNumber,
				(aContext, aNumber) -> String.format(
						"%d-%s-%s-%s%s",
						aContext.getYear(),
						aContext.getCarModelType().getItemCode(),
						aContext.getMarketCode(),
						aContext.getMandantCode(),
						aNumber));
		carModelSetCodeGenerator = createCarModelBusinessCodeGenerator(
				10,
				3,
				BCcCarModelNumberSequenceEO::getNextCarModelSetNumber,
				BCcCarModelNumberSequenceEO::setNextCarModelSetNumber,
				(aContext, aNumber) -> String.format(
						"%d-%s-%s-%s%s",
						aContext.getYear(),
						aContext.getCarModelType().getItemCode(),
						aContext.getMarketCode(),
						aContext.getMandantCode(),
						aNumber));

		customerBusinessCodeGenerator = createCustomerBusinessCodeGenerator(
				5,
				6,
				BCcCustomerNumberSequenceEO::getNextCustomerNumber,
				BCcCustomerNumberSequenceEO::setNextCustomerNumber,
				(aContext, aNumber) -> String.format(
						BCsCommonConsts.PUBLIC_DATA_CODE_PREFIX + "%s%s",
						aContext.getMarketCode(),
						aNumber));

		customerPaymentTermApprovalCodeGenerator = createCustomerPaymentTermBusinessCodeGenerator(
				10,
				5,
				BCcCustomerPaymentTermSequenceEO::getNextCustomerPaymentTermApprovalNumber,
				BCcCustomerPaymentTermSequenceEO::setNextCustomerPaymentTermApprovalNumber,
				(aContext, aNumber) -> String.format(
						BCsCommonConsts.PUBLIC_DATA_CODE_PREFIX + "PW-%s-%02d-%s",
						aContext.getMarketCode(),
						aContext.getYear() % 2000,
						aNumber));

		protocolCodeGenerator = createProtocolBusinessCodeGenerator(
				10,
				5,
				BCcProtocolNumberSequenceEO::getNextProtocolNumber,
				BCcProtocolNumberSequenceEO::setNextProtocolNumber,
				(aContext, aNumber) -> String.format(
						"P-%s%s-%02d%02d-%s",
						aContext.getMandantCode(),
						aContext.getMarketCode(),
						aContext.getYear() % 2000,
						aContext.getMonth(),
						aNumber));
		protocolCarModelCodeGenerator = createProtocolBusinessCodeGenerator(
				50,
				6,
				BCcProtocolNumberSequenceEO::getNextProtocolCarModelNumber,
				BCcProtocolNumberSequenceEO::setNextProtocolCarModelNumber,
				(aContext, aNumber) -> String.format(
						"PD-%s%s-%02d%02d-%s",
						aContext.getMandantCode(),
						aContext.getMarketCode(),
						aContext.getYear() % 2000,
						aContext.getMonth(),
						aNumber));
		protocolRequestCodeGenerator = createProtocolBusinessCodeGenerator(
				10,
				5,
				BCcProtocolNumberSequenceEO::getNextProtocolRequestNumber,
				BCcProtocolNumberSequenceEO::setNextProtocolRequestNumber,
				(aContext, aNumber) -> String.format(
						"R-%s%s-%02d%02d-%s",
						aContext.getMandantCode(),
						aContext.getMarketCode(),
						aContext.getYear() % 2000,
						aContext.getMonth(),
						aNumber));
		protocolRequestCarModelCodeGenerator = createProtocolBusinessCodeGenerator(
				50,
				5,
				BCcProtocolNumberSequenceEO::getNextProtocolRequestCarModelNumber,
				BCcProtocolNumberSequenceEO::setNextProtocolRequestCarModelNumber,
				(aContext, aNumber) -> String.format(
						"RD-%s%s-%02d%02d-%s",
						aContext.getMandantCode(),
						aContext.getMarketCode(),
						aContext.getYear() % 2000,
						aContext.getMonth(),
						aNumber));
		protocolBaseConditionCodeGenerator = createProtocolBusinessCodeGenerator(
				5,
				5,
				BCcProtocolNumberSequenceEO::getNextProtocolBaseConditionNumber,
				BCcProtocolNumberSequenceEO::setNextProtocolBaseConditionNumber,
				(aContext, aNumber) -> String.format(
						BCsCommonConsts.PUBLIC_DATA_CODE_PREFIX + "PBC-%s%s-%02d-%s",
						aContext.getMandantCode(),
						aContext.getMarketCode(),
						aContext.getYear() % 2000,
						aNumber));
		protocolTypeCodeGenerator = createProtocolBusinessCodeGenerator(
				5,
				5,
				BCcProtocolNumberSequenceEO::getNextProtocolTypeNumber,
				BCcProtocolNumberSequenceEO::setNextProtocolTypeNumber,
				(aContext, aNumber) -> String.format(
						BCsCommonConsts.PUBLIC_DATA_CODE_PREFIX + "PT-%s%s-%02d-%s",
						aContext.getMandantCode(),
						aContext.getMarketCode(),
						aContext.getYear() % 2000,
						aNumber));
		scoringGroupCodeGenerator = createProtocolBusinessCodeGenerator(
				5,
				6,
				BCcProtocolNumberSequenceEO::getNextScoringGroupNumber,
				BCcProtocolNumberSequenceEO::setNextScoringGroupNumber,
				(aContext, aNumber) -> String.format(
						BCsCommonConsts.PUBLIC_DATA_CODE_PREFIX + "SG-%s%s-%02d-%s",
						aContext.getMandantCode(),
						aContext.getMarketCode(),
						aContext.getYear() % 2000,
						aNumber));

		subSubChannelCodeGenerator = createSubSubBusinessCodeGenerator(
				5,
				5,
				BCcSubSubChannelSequenceEO::getNextSubSubChannelNumber,
				BCcSubSubChannelSequenceEO::setNextSubSubChannelNumber,
				(aContext, aNumber) -> String.format(
						BCsCommonConsts.PUBLIC_DATA_CODE_PREFIX + "SSC-%s-%s",
						aContext.getMarketCode(),
						aNumber));

		bonusCodeGenerator = createBonusBusinessCodeGenerator(
				10,
				5,
				BCcBonusNumberSequenceEO::getNextBonusNumber,
				BCcBonusNumberSequenceEO::setNextBonusNumber,
				(aContext, aNumber) -> String.format(
						"B-%s%s-%02d%02d-%s",
						aContext.getMandantCode(),
						aContext.getMarketCode(),
						aContext.getYear() % 2000,
						aContext.getMonth(),
						aNumber
				));

		bonusCustomerCodeGenerator = createBonusBusinessCodeGenerator(
				50,
				6,
				BCcBonusNumberSequenceEO::getNextBonusCustomerNumber,
				BCcBonusNumberSequenceEO::setNextBonusCustomerNumber,
				(aContext, aNumber) -> String.format(
						"BCU-%s%s-%02d%02d-%s",
						aContext.getMandantCode(),
						aContext.getMarketCode(),
						aContext.getYear() % 2000,
						aContext.getMonth(),
						aNumber
				));

		bonusCarModelCodeGenerator = createBonusBusinessCodeGenerator(
				50,
				6,
				BCcBonusNumberSequenceEO::getNextBonusCarModelNumber,
				BCcBonusNumberSequenceEO::setNextBonusCarModelNumber,
				(aContext, aNumber) -> String.format(
						"BCM-%s%s-%02d%02d-%s",
						aContext.getMandantCode(),
						aContext.getMarketCode(),
						aContext.getYear() % 2000,
						aContext.getMonth(),
						aNumber
				));

		financialApprovalCodeGenerator = createFinancialApprovalBusinessCodeGenerator(
				10,
				5,
				BCcFinancialApprovalNumberSequenceEO::getNextFinancialApprovalNumber,
				BCcFinancialApprovalNumberSequenceEO::setNextFinancialApprovalNumber,
				(aContext, aNumber) -> String.format(
						BCsCommonConsts.PUBLIC_DATA_CODE_PREFIX + "FA-%s%s-%02d-%s",
						aContext.getMandantCode(),
						aContext.getMarketCode(),
						aContext.getYear() % 2000,
						aNumber));

		financialApprovalAuthorizationCodeGenerator = createFinancialApprovalBusinessCodeGenerator(
				10,
				5,
				BCcFinancialApprovalNumberSequenceEO::getNextFinancialApprovalAuthorizationNumber,
				BCcFinancialApprovalNumberSequenceEO::setNextFinancialApprovalAuthorizationNumber,
				(aContext, aNumber) -> String.format(
						BCsCommonConsts.PUBLIC_DATA_CODE_PREFIX + "FAA-%s%s-%02d-%s",
						aContext.getMandantCode(),
						aContext.getMarketCode(),
						aContext.getYear() % 2000,
						aNumber));

		financialApprovalTypeCodeGenerator = createFinancialApprovalBusinessCodeGenerator(
				10,
				5,
				BCcFinancialApprovalNumberSequenceEO::getNextFinancialApprovalTypeNumber,
				BCcFinancialApprovalNumberSequenceEO::setNextFinancialApprovalTypeNumber,
				(aContext, aNumber) -> String.format(
						BCsCommonConsts.PUBLIC_DATA_CODE_PREFIX + "W-%s%s-%02d-%s",
						aContext.getMandantCode(),
						aContext.getMarketCode(),
						aContext.getYear() % 2000,
						aNumber));

		userNumberCodeGenerator = createUserNumberBusinessCodeGenerator(
				5,
				6,
				BCcUserNumberSequenceEO::getNextUserNumber,
				BCcUserNumberSequenceEO::setNextUserNumber,
				(aContext, aNumber) -> String.format(BCsCommonConsts.PUBLIC_DATA_CODE_PREFIX + "U%s", aNumber));

	}

	@Override
	public String generateCarModelCode(BCcDataId aMarketMandantId, BCnCarModelType aCarModelType, Integer aYear) {
		BCcCarModelNumberSequenceContext context = resolveCarModelNumberSequenceContext(
				aMarketMandantId,
				aCarModelType,
				aYear);
		String code = carModelCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateCarModelSetCode(BCcDataId aMarketMandantId, BCnCarModelType aCarModelSetType, Integer aYear) {
		BCcCarModelNumberSequenceContext context = resolveCarModelNumberSequenceContext(
				aMarketMandantId,
				aCarModelSetType,
				aYear);
		String code = carModelSetCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateCustomerCode(BCcDataId aMarketId) {
		BCcCustomerNumberSequenceContext context = resolveCustomerNumberSequenceContext(aMarketId);
		String code = customerBusinessCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateCustomerPaymentTermApprovalCode(BCcDataId aMarketId, Integer aYear) {
		BCcCustomerPaymentTermNumberSequenceContext context = resolveCustomerPaymentTermNumberSequenceContext(aMarketId, aYear);
		String code = customerPaymentTermApprovalCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateProtocolCode(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth) {
		BCcProtocolNumberSequenceContext context = resolveProtocolNumberSequenceContext(aMarketMandantId, aYear, aMonth);
		String code = protocolCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateProtocolCarModelCode(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth) {
		BCcProtocolNumberSequenceContext context = resolveProtocolNumberSequenceContext(aMarketMandantId, aYear, aMonth);
		String code = protocolCarModelCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateProtocolRequestCode(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth) {
		BCcProtocolNumberSequenceContext context = resolveProtocolNumberSequenceContext(aMarketMandantId, aYear, aMonth);
		String code = protocolRequestCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateProtocolRequestCarModelCode(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth) {
		BCcProtocolNumberSequenceContext context = resolveProtocolNumberSequenceContext(aMarketMandantId, aYear, aMonth);
		String code = protocolRequestCarModelCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateProtocolBaseConditionCode(BCcDataId aMarketMandantId, Integer aYear) {
		BCcProtocolNumberSequenceContext context = resolveProtocolNumberSequenceContext(aMarketMandantId, aYear, null);
		String code = protocolBaseConditionCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateProtocolTypeCode(BCcDataId aMarketMandantId, Integer aYear) {
		BCcProtocolNumberSequenceContext context = resolveProtocolNumberSequenceContext(aMarketMandantId, aYear, null);
		String code = protocolTypeCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateScoringGroupCode(BCcDataId aMarketMandantId, Integer aYear) {
		BCcProtocolNumberSequenceContext context = resolveProtocolNumberSequenceContext(aMarketMandantId, aYear, null);
		String code = scoringGroupCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateSubSubChannelCode(BCcDataId aMarketId) {
		BCcSubSubChannelNumberSequenceContext context = resolveSubChannelNumberSequenceContext(aMarketId);
		String code = subSubChannelCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateBonusCode(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth) {
		BCcBonusNumberSequenceContext context = resolveBonusNumberSequenceContext(aMarketMandantId, aYear, aMonth);
		String code = bonusCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateBonusCarModelCode(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth) {
		BCcBonusNumberSequenceContext context = resolveBonusNumberSequenceContext(aMarketMandantId, aYear, aMonth);
		String code = bonusCarModelCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateBonusCustomerCode(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth) {
		BCcBonusNumberSequenceContext context = resolveBonusNumberSequenceContext(aMarketMandantId, aYear, aMonth);
		String code = bonusCustomerCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateFinancialApprovalCode(BCcDataId aMarketMandantId, Integer aYear) {
		BCcFinancialApprovalNumberSequenceContext context = resolveFinancialApprovalNumberSequenceContext(aMarketMandantId, aYear);
		String code = financialApprovalCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateFinancialApprovalAuthorizationCode(BCcDataId aMarketMandantId, Integer aYear) {
		BCcFinancialApprovalNumberSequenceContext context = resolveFinancialApprovalNumberSequenceContext(aMarketMandantId, aYear);
		String code = financialApprovalAuthorizationCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateFinancialApprovalTypeCode(BCcDataId aMarketMandantId, Integer aYear) {
		BCcFinancialApprovalNumberSequenceContext context = resolveFinancialApprovalNumberSequenceContext(aMarketMandantId, aYear);
		String code = financialApprovalTypeCodeGenerator.generateCode(context);
		return code;
	}

	@Override
	public String generateUserCode() {
		BCcUserNumberSequenceContext context = new BCcUserNumberSequenceContext();
		String code = userNumberCodeGenerator.generateCode(context);
		return code;
	}

	private BCcCarModelNumberSequenceContext resolveCarModelNumberSequenceContext(
			BCcDataId aMarketMandantId,
			BCnCarModelType aCarModelType,
			Integer aYear) {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		BCcCarModelNumberSequenceContext context = new BCcCarModelNumberSequenceContext(
				marketMandantEO.getMarketMandantId(),
				marketMandantEO.getMarket().getMarketCode(),
				marketMandantEO.getMandant().getMandantCode(),
				aCarModelType,
				aYear);

		return context;
	}

	private BCcCarModelBusinessCodeGenerator createCarModelBusinessCodeGenerator(
			int aFetchSize,
			int aNumberSize,
			Function<BCcCarModelNumberSequenceEO, Integer> aCurrentNextNumberGetter,
			BiConsumer<BCcCarModelNumberSequenceEO, Integer> aNextNumberSetter,
			BiFunction<BCcCarModelNumberSequenceContext, String, String> aCodeFormatter) {

		return new BCcCarModelBusinessCodeGenerator(
				aFetchSize,
				aNumberSize,
				businessCodeGeneratorStrategy,
				this::resolveCarModelNumberSequence,
				aCurrentNextNumberGetter,
				aNextNumberSetter,
				aCodeFormatter);
	}

	private BCcCarModelNumberSequenceEO resolveCarModelNumberSequence(BCcCarModelNumberSequenceContext aContext) {
		BCcCarModelNumberSequenceEO carModelNumberSequenceEO = daoManager.getCarModelDAO().findOrCreateCarModelNumberSequence(
				aContext.getMarketMandantId(),
				aContext.getCarModelType(),
				aContext.getYear());
		return carModelNumberSequenceEO;
	}

	private BCcCustomerBusinessCodeGenerator createCustomerBusinessCodeGenerator(
			int aFetchSize,
			int aNumberSize,
			Function<BCcCustomerNumberSequenceEO, Integer> aCurrentNextNumberGetter,
			BiConsumer<BCcCustomerNumberSequenceEO, Integer> aNextNumberSetter,
			BiFunction<BCcCustomerNumberSequenceContext, String, String> aCodeFormatter) {

		return new BCcCustomerBusinessCodeGenerator(
				aFetchSize,
				aNumberSize,
				businessCodeGeneratorStrategy,
				this::resolveCustomerNumberSequence,
				aCurrentNextNumberGetter,
				aNextNumberSetter,
				aCodeFormatter);
	}

	private BCcCustomerNumberSequenceContext resolveCustomerNumberSequenceContext(BCcDataId aMarketId) {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);

		BCcCustomerNumberSequenceContext context = new BCcCustomerNumberSequenceContext(
				marketEO.getMarketId(),
				marketEO.getMarketCode());

		return context;

	}

	private BCcCustomerNumberSequenceEO resolveCustomerNumberSequence(BCcCustomerNumberSequenceContext aContext) {
		BCcCustomerNumberSequenceEO customerNumberSequenceEO = daoManager.getCustomerDAO().findOrCreateCustomerNumberSequence(
				aContext.getMarketId());
		return customerNumberSequenceEO;
	}

	private BCcCustomerPaymentTermBusinessCodeGenerator createCustomerPaymentTermBusinessCodeGenerator(
			int aFetchSize,
			int aNumberSize,
			Function<BCcCustomerPaymentTermSequenceEO, Integer> aCurrentNextNumberGetter,
			BiConsumer<BCcCustomerPaymentTermSequenceEO, Integer> aNextNumberSetter,
			BiFunction<BCcCustomerPaymentTermNumberSequenceContext, String, String> aCodeFormatter) {

		return new BCcCustomerPaymentTermBusinessCodeGenerator(
				aFetchSize,
				aNumberSize,
				businessCodeGeneratorStrategy,
				this::resolveCustomerPaymentTermNumberSequence,
				aCurrentNextNumberGetter,
				aNextNumberSetter,
				aCodeFormatter);
	}

	private BCcCustomerPaymentTermSequenceEO resolveCustomerPaymentTermNumberSequence(BCcCustomerPaymentTermNumberSequenceContext aContext) {
		BCcCustomerPaymentTermSequenceEO customerPaymentTermSequenceEO = daoManager.getCustomerDAO().findOrCreateCustomerPaymentTermSequence(
				aContext.getMarketId(),
				aContext.year);
		return customerPaymentTermSequenceEO;
	}

	private BCcCustomerPaymentTermNumberSequenceContext resolveCustomerPaymentTermNumberSequenceContext(
			BCcDataId aMarketId, Integer aYear) {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);

		BCcCustomerPaymentTermNumberSequenceContext context = new BCcCustomerPaymentTermNumberSequenceContext(
				marketEO.getMarketId(),
				marketEO.getMarketCode(),
				aYear);

		return context;

	}

	private BCcProtocolBusinessCodeGenerator createProtocolBusinessCodeGenerator(
			int aFetchSize,
			int aNumberSize,
			Function<BCcProtocolNumberSequenceEO, Integer> aCurrentNextNumberGetter,
			BiConsumer<BCcProtocolNumberSequenceEO, Integer> aNextNumberSetter,
			BiFunction<BCcProtocolNumberSequenceContext, String, String> aCodeFormatter) {

		return new BCcProtocolBusinessCodeGenerator(
				aFetchSize,
				aNumberSize,
				businessCodeGeneratorStrategy,
				this::resolveProtocolNumberSequence,
				aCurrentNextNumberGetter,
				aNextNumberSetter,
				aCodeFormatter);
	}

	private BCcProtocolNumberSequenceContext resolveProtocolNumberSequenceContext(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth) {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		BCcProtocolNumberSequenceContext context = new BCcProtocolNumberSequenceContext(
				marketMandantEO.getMarketMandantId(),
				marketMandantEO.getMarket().getMarketCode(),
				marketMandantEO.getMandant().getMandantCode(),
				aYear,
				aMonth);
		return context;
	}

	private BCcProtocolNumberSequenceEO resolveProtocolNumberSequence(BCcProtocolNumberSequenceContext aContext) {
		BCcProtocolNumberSequenceEO protocolNumberSequenceEO = daoManager.getProtocolDAO().findOrCreateProtocolNumberSequence(
				aContext.getMarketMandantId(),
				aContext.getYear());
		return protocolNumberSequenceEO;
	}

	private BCcSubSubChannelBusinessCodeGenerator createSubSubBusinessCodeGenerator(
			int aFetchSize,
			int aNumberSize,
			Function<BCcSubSubChannelSequenceEO, Integer> aCurrentNextNumberGetter,
			BiConsumer<BCcSubSubChannelSequenceEO, Integer> aNextNumberSetter,
			BiFunction<BCcSubSubChannelNumberSequenceContext, String, String> aCodeFormatter) {

		return new BCcSubSubChannelBusinessCodeGenerator(
				aFetchSize,
				aNumberSize,
				businessCodeGeneratorStrategy,
				this::resolveSubSubChannelNumberSequence,
				aCurrentNextNumberGetter,
				aNextNumberSetter,
				aCodeFormatter);
	}

	private BCcSubSubChannelNumberSequenceContext resolveSubChannelNumberSequenceContext(BCcDataId aMarketId) {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);
		BCcSubSubChannelNumberSequenceContext context = new BCcSubSubChannelNumberSequenceContext(
				marketEO.getMarketId(),
				marketEO.getMarketCode());
		return context;
	}

	private BCcSubSubChannelSequenceEO resolveSubSubChannelNumberSequence(BCcSubSubChannelNumberSequenceContext aContext) {
		BCcSubSubChannelSequenceEO subSubChannelSequenceEO = daoManager.getProtocolDAO().findOrCreateSubSubChannelNumberSequence(
				aContext.getMarketId());
		return subSubChannelSequenceEO;
	}

	private BCcBonusBusinessCodeGenerator createBonusBusinessCodeGenerator(
			int aFetchSize,
			int aNumberSize,
			Function<BCcBonusNumberSequenceEO, Integer> aCurrentNextNumberGetter,
			BiConsumer<BCcBonusNumberSequenceEO, Integer> aNextNumberSetter,
			BiFunction<BCcBonusNumberSequenceContext, String, String> aCodeFormatter) {

		return new BCcBonusBusinessCodeGenerator(
				aFetchSize,
				aNumberSize,
				businessCodeGeneratorStrategy,
				this::resolveBonusNumberSequence,
				aCurrentNextNumberGetter,
				aNextNumberSetter,
				aCodeFormatter);
	}

	private BCcBonusNumberSequenceContext resolveBonusNumberSequenceContext(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth) {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		BCcBonusNumberSequenceContext context = new BCcBonusNumberSequenceContext(
				marketMandantEO.getMarketMandantId(),
				marketMandantEO.getMarket().getMarketCode(),
				marketMandantEO.getMandant().getMandantCode(),
				aYear,
				aMonth);
		return context;
	}

	private BCcBonusNumberSequenceEO resolveBonusNumberSequence(BCcBonusNumberSequenceContext aContext) {
		BCcBonusNumberSequenceEO bonusNumberSequenceEO = daoManager.getBonusDAO().findOrCreateBonusNumberSequence(
				aContext.getMarketMandantId(),
				aContext.getYear());
		return bonusNumberSequenceEO;
	}

	private BCcFinancialApprovalBusinessCodeGenerator createFinancialApprovalBusinessCodeGenerator(
			int aFetchSize,
			int aNumberSize,
			Function<BCcFinancialApprovalNumberSequenceEO, Integer> aCurrentNextNumberGetter,
			BiConsumer<BCcFinancialApprovalNumberSequenceEO, Integer> aNextNumberSetter,
			BiFunction<BCcFinancialApprovalNumberSequenceContext, String, String> aCodeFormatter) {

		return new BCcFinancialApprovalBusinessCodeGenerator(
				aFetchSize,
				aNumberSize,
				businessCodeGeneratorStrategy,
				this::resolveFinancialApprovalNumberSequence,
				aCurrentNextNumberGetter,
				aNextNumberSetter,
				aCodeFormatter);
	}

	private BCcFinancialApprovalNumberSequenceContext resolveFinancialApprovalNumberSequenceContext(
			BCcDataId aMarketMandantId,
			Integer aYear) {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
		BCcFinancialApprovalNumberSequenceContext context = new BCcFinancialApprovalNumberSequenceContext(
				marketMandantEO.getMarketMandantId(),
				marketMandantEO.getMarket().getMarketCode(),
				marketMandantEO.getMandant().getMandantCode(),
				aYear);
		return context;
	}

	private BCcFinancialApprovalNumberSequenceEO resolveFinancialApprovalNumberSequence(BCcFinancialApprovalNumberSequenceContext aContext) {
		BCcFinancialApprovalNumberSequenceEO financialApprovalNumberSequenceEO = daoManager.getFinanceDAO().findOrCreateFinancialApprovalNumberSequence(
				aContext.getMarketMandantId(),
				aContext.getYear());
		return financialApprovalNumberSequenceEO;
	}

	private BCcUserNumberBusinessCodeGenerator createUserNumberBusinessCodeGenerator(
			int aFetchSize,
			int aNumberSize,
			Function<BCcUserNumberSequenceEO, Integer> aCurrentNextNumberGetter,
			BiConsumer<BCcUserNumberSequenceEO, Integer> aNextNumberSetter,
			BiFunction<BCcUserNumberSequenceContext, String, String> aCodeFormatter) {

		return new BCcUserNumberBusinessCodeGenerator(
				aFetchSize,
				aNumberSize,
				businessCodeGeneratorStrategy,
				this::resolveUserNumberSequence,
				aCurrentNextNumberGetter,
				aNextNumberSetter,
				aCodeFormatter);
	}

	private BCcUserNumberSequenceEO resolveUserNumberSequence(BCcUserNumberSequenceContext aUserNumberSequenceContext) {
		BCcUserNumberSequenceEO userNumberSequenceEO = daoManager.getSystemDAO().findOrCreateUserNumberSequence();

		return userNumberSequenceEO;
	}

	private static class BCcCarModelBusinessCodeGenerator
			extends BCcSimpleBusinessCodeGenerator<BCcCarModelNumberSequenceContext, BCcCarModelNumberSequenceEO> {

		/**
		 * @param aFetchSize fetch size
		 * @param aNumberSize number
		 * @param aStrategy strategy
		 * @param aNumberSequenceResolver number sequence resolver
		 * @param aCurrentNextNumberGetter current next
		 * @param aNextNumberSetter next number setter
		 * @param aCodeFormatter code formatter
		 */
		public BCcCarModelBusinessCodeGenerator(
				int aFetchSize,
				int aNumberSize,
				BCiBusinessCodeGeneratorStrategy aStrategy,
				Function<BCcCarModelNumberSequenceContext, BCcCarModelNumberSequenceEO> aNumberSequenceResolver,
				Function<BCcCarModelNumberSequenceEO, Integer> aCurrentNextNumberGetter,
				BiConsumer<BCcCarModelNumberSequenceEO, Integer> aNextNumberSetter,
				BiFunction<BCcCarModelNumberSequenceContext, String, String> aCodeFormatter) {
			super(aFetchSize, aNumberSize, aStrategy, aNumberSequenceResolver, aCurrentNextNumberGetter, aNextNumberSetter, aCodeFormatter);
		}
	}

	private static final class BCcCarModelNumberSequenceContext {
		private final BCcDataId marketMandantId;
		private final String marketCode;
		private final String mandantCode;
		private final Integer year;
		private final BCnCarModelType carModelType;

		private BCcCarModelNumberSequenceContext(
				BCcDataId aMarketMandantId,
				String aMarketCode,
				String aMandantCode,
				BCnCarModelType aCarModelType, Integer aYear) {
			marketMandantId = aMarketMandantId;
			marketCode = aMarketCode;
			mandantCode = aMandantCode;
			year = aYear;
			carModelType = aCarModelType;
		}

		public BCcDataId getMarketMandantId() {
			return marketMandantId;
		}

		public String getMarketCode() {
			return marketCode;
		}

		public String getMandantCode() {
			return mandantCode;
		}

		public Integer getYear() {
			return year;
		}

		public BCnCarModelType getCarModelType() {
			return carModelType;
		}
	}

	private static class BCcCustomerBusinessCodeGenerator
			extends BCcSimpleBusinessCodeGenerator<BCcCustomerNumberSequenceContext, BCcCustomerNumberSequenceEO> {

		/**
		 * @param aFetchSize fetch size
		 * @param aNumberSize number
		 * @param aStrategy strategy
		 * @param aNumberSequenceResolver number sequence resolver
		 * @param aCurrentNextNumberGetter current next
		 * @param aNextNumberSetter next number setter
		 * @param aCodeFormatter code formatter
		 */
		BCcCustomerBusinessCodeGenerator(
				int aFetchSize,
				int aNumberSize,
				BCiBusinessCodeGeneratorStrategy aStrategy,
				Function<BCcCustomerNumberSequenceContext, BCcCustomerNumberSequenceEO> aNumberSequenceResolver,
				Function<BCcCustomerNumberSequenceEO, Integer> aCurrentNextNumberGetter,
				BiConsumer<BCcCustomerNumberSequenceEO, Integer> aNextNumberSetter,
				BiFunction<BCcCustomerNumberSequenceContext, String, String> aCodeFormatter) {
			super(aFetchSize, aNumberSize, aStrategy, aNumberSequenceResolver, aCurrentNextNumberGetter, aNextNumberSetter, aCodeFormatter);
		}
	}

	private static final class BCcCustomerNumberSequenceContext {
		private final BCcDataId marketId;
		private final String marketCode;

		private BCcCustomerNumberSequenceContext(
				BCcDataId aMarketId,
				String aMarketCode) {
			marketId = aMarketId;
			marketCode = aMarketCode;
		}

		public BCcDataId getMarketId() {
			return marketId;
		}

		public String getMarketCode() {
			return marketCode;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}

			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}

			BCcCustomerNumberSequenceContext that = (BCcCustomerNumberSequenceContext) aO;

			return new EqualsBuilder().append(
					marketId,
					that.marketId).isEquals();
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(marketId).toHashCode();
		}
	}

	private static class BCcCustomerPaymentTermBusinessCodeGenerator
			extends BCcSimpleBusinessCodeGenerator<BCcCustomerPaymentTermNumberSequenceContext, BCcCustomerPaymentTermSequenceEO> {

		/**
		 * @param aFetchSize fetch size
		 * @param aNumberSize number
		 * @param aStrategy strategy
		 * @param aNumberSequenceResolver number sequence resolver
		 * @param aCurrentNextNumberGetter current next
		 * @param aNextNumberSetter next number setter
		 * @param aCodeFormatter code formatter
		 */
		BCcCustomerPaymentTermBusinessCodeGenerator(
				int aFetchSize,
				int aNumberSize,
				BCiBusinessCodeGeneratorStrategy aStrategy,
				Function<BCcCustomerPaymentTermNumberSequenceContext, BCcCustomerPaymentTermSequenceEO> aNumberSequenceResolver,
				Function<BCcCustomerPaymentTermSequenceEO, Integer> aCurrentNextNumberGetter,
				BiConsumer<BCcCustomerPaymentTermSequenceEO, Integer> aNextNumberSetter,
				BiFunction<BCcCustomerPaymentTermNumberSequenceContext, String, String> aCodeFormatter) {
			super(aFetchSize, aNumberSize, aStrategy, aNumberSequenceResolver, aCurrentNextNumberGetter, aNextNumberSetter, aCodeFormatter);
		}
	}

	private static final class BCcCustomerPaymentTermNumberSequenceContext {

		private final BCcDataId marketId;
		private final String marketCode;
		private final Integer year;

		private BCcCustomerPaymentTermNumberSequenceContext(
				BCcDataId aMarketId,
				String aMarketCode,
				Integer aYear) {
			marketId = aMarketId;
			marketCode = aMarketCode;
			year = aYear;
		}

		public BCcDataId getMarketId() {
			return marketId;
		}

		public String getMarketCode() {
			return marketCode;
		}

		public Integer getYear() {
			return year;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}

			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}

			BCcCustomerPaymentTermNumberSequenceContext that = (BCcCustomerPaymentTermNumberSequenceContext) aO;

			return new EqualsBuilder().append(year, that.year).append(
					marketId,
					that.marketId).isEquals();

		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(marketId).append(year).toHashCode();
		}
	}

	private static class BCcProtocolBusinessCodeGenerator
			extends BCcSimpleBusinessCodeGenerator<BCcProtocolNumberSequenceContext, BCcProtocolNumberSequenceEO> {

		/**
		 * @param aFetchSize fetch size
		 * @param aNumberSize number
		 * @param aStrategy strategy
		 * @param aNumberSequenceResolver number sequence resolver
		 * @param aCurrentNextNumberGetter current next
		 * @param aNextNumberSetter next number setter
		 * @param aCodeFormatter code formatter
		 */
		public BCcProtocolBusinessCodeGenerator(
				int aFetchSize,
				int aNumberSize,
				BCiBusinessCodeGeneratorStrategy aStrategy,
				Function<BCcProtocolNumberSequenceContext, BCcProtocolNumberSequenceEO> aNumberSequenceResolver,
				Function<BCcProtocolNumberSequenceEO, Integer> aCurrentNextNumberGetter,
				BiConsumer<BCcProtocolNumberSequenceEO, Integer> aNextNumberSetter,
				BiFunction<BCcProtocolNumberSequenceContext, String, String> aCodeFormatter) {
			super(aFetchSize, aNumberSize, aStrategy, aNumberSequenceResolver, aCurrentNextNumberGetter, aNextNumberSetter, aCodeFormatter);
		}
	}

	private static final class BCcProtocolNumberSequenceContext {

		private final BCcDataId marketMandantId;
		private final String marketCode;
		private final String mandantCode;
		private final Integer year;
		private final Integer month;

		private BCcProtocolNumberSequenceContext(
				BCcDataId aMarketMandantId,
				String aMarketCode,
				String aMandantCode,
				Integer aYear,
				Integer aMonth) {
			marketMandantId = aMarketMandantId;
			marketCode = aMarketCode;
			mandantCode = aMandantCode;
			year = aYear;
			month = aMonth;
		}

		private BCcDataId getMarketMandantId() {
			return marketMandantId;
		}

		private String getMarketCode() {
			return marketCode;
		}

		private String getMandantCode() {
			return mandantCode;
		}

		private Integer getYear() {
			return year;
		}

		private Integer getMonth() {
			return month;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}

			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}

			BCcProtocolNumberSequenceContext that = (BCcProtocolNumberSequenceContext) aO;

			return new EqualsBuilder().append(year, that.year).append(
					marketMandantId,
					that.marketMandantId).isEquals();
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(marketMandantId).append(year).toHashCode();
		}
	}

	private static class BCcSubSubChannelBusinessCodeGenerator
			extends BCcSimpleBusinessCodeGenerator<BCcSubSubChannelNumberSequenceContext, BCcSubSubChannelSequenceEO> {

		/**
		 * @param aFetchSize fetch size
		 * @param aNumberSize number
		 * @param aStrategy strategy
		 * @param aNumberSequenceResolver number sequence resolver
		 * @param aCurrentNextNumberGetter current next
		 * @param aNextNumberSetter next number setter
		 * @param aCodeFormatter code formatter
		 */
		BCcSubSubChannelBusinessCodeGenerator(
				int aFetchSize,
				int aNumberSize,
				BCiBusinessCodeGeneratorStrategy aStrategy,
				Function<BCcSubSubChannelNumberSequenceContext, BCcSubSubChannelSequenceEO> aNumberSequenceResolver,
				Function<BCcSubSubChannelSequenceEO, Integer> aCurrentNextNumberGetter,
				BiConsumer<BCcSubSubChannelSequenceEO, Integer> aNextNumberSetter,
				BiFunction<BCcSubSubChannelNumberSequenceContext, String, String> aCodeFormatter) {
			super(aFetchSize, aNumberSize, aStrategy, aNumberSequenceResolver, aCurrentNextNumberGetter, aNextNumberSetter, aCodeFormatter);
		}
	}

	private static final class BCcSubSubChannelNumberSequenceContext {
		private final BCcDataId marketId;
		private final String marketCode;

		private BCcSubSubChannelNumberSequenceContext(
				BCcDataId aMarketId,
				String aMarketCode) {
			marketId = aMarketId;
			marketCode = aMarketCode;
		}

		/**
		 * @return the marketId
		 */
		public BCcDataId getMarketId() {
			return marketId;
		}

		/**
		 * @return the marketCode
		 */
		public String getMarketCode() {
			return marketCode;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}

			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}

			BCcSubSubChannelNumberSequenceContext that = (BCcSubSubChannelNumberSequenceContext) aO;

			return new EqualsBuilder().append(marketId, that.marketId).isEquals();
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(marketId).toHashCode();
		}
	}

	private static class BCcBonusBusinessCodeGenerator
			extends BCcSimpleBusinessCodeGenerator<BCcBonusNumberSequenceContext, BCcBonusNumberSequenceEO> {

		/**
		 * @param aFetchSize fetch size
		 * @param aNumberSize number
		 * @param aStrategy strategy
		 * @param aNumberSequenceResolver number sequence resolver
		 * @param aCurrentNextNumberGetter current next
		 * @param aNextNumberSetter next number setter
		 * @param aCodeFormatter code formatter
		 */
		BCcBonusBusinessCodeGenerator(
				int aFetchSize,
				int aNumberSize,
				BCiBusinessCodeGeneratorStrategy aStrategy,
				Function<BCcBonusNumberSequenceContext, BCcBonusNumberSequenceEO> aNumberSequenceResolver,
				Function<BCcBonusNumberSequenceEO, Integer> aCurrentNextNumberGetter,
				BiConsumer<BCcBonusNumberSequenceEO, Integer> aNextNumberSetter,
				BiFunction<BCcBonusNumberSequenceContext, String, String> aCodeFormatter) {
			super(aFetchSize, aNumberSize, aStrategy, aNumberSequenceResolver, aCurrentNextNumberGetter, aNextNumberSetter, aCodeFormatter);
		}
	}

	private static final class BCcBonusNumberSequenceContext {

		private final BCcDataId marketMandantId;
		private final String marketCode;
		private final String mandantCode;
		private final Integer year;
		private final Integer month;

		private BCcBonusNumberSequenceContext(
				BCcDataId aMarketMandantId,
				String aMarketCode,
				String aMandantCode,
				Integer aYear,
				Integer aMonth) {
			marketMandantId = aMarketMandantId;
			marketCode = aMarketCode;
			mandantCode = aMandantCode;
			year = aYear;
			month = aMonth;
		}

		private BCcDataId getMarketMandantId() {
			return marketMandantId;
		}

		private String getMarketCode() {
			return marketCode;
		}

		private String getMandantCode() {
			return mandantCode;
		}

		private Integer getYear() {
			return year;
		}

		private Integer getMonth() {
			return month;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}

			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}

			BCcBonusNumberSequenceContext that = (BCcBonusNumberSequenceContext) aO;

			return new EqualsBuilder().append(year, that.year).append(
					marketMandantId,
					that.marketMandantId).isEquals();
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(marketMandantId).append(year).toHashCode();
		}
	}

	private static class BCcFinancialApprovalBusinessCodeGenerator
			extends BCcSimpleBusinessCodeGenerator<BCcFinancialApprovalNumberSequenceContext, BCcFinancialApprovalNumberSequenceEO> {

		/**
		 * @param aFetchSize fetch size
		 * @param aNumberSize number
		 * @param aStrategy strategy
		 * @param aNumberSequenceResolver number sequence resolver
		 * @param aCurrentNextNumberGetter current next
		 * @param aNextNumberSetter next number setter
		 * @param aCodeFormatter code formatter
		 */
		public BCcFinancialApprovalBusinessCodeGenerator(
				int aFetchSize,
				int aNumberSize,
				BCiBusinessCodeGeneratorStrategy aStrategy,
				Function<BCcFinancialApprovalNumberSequenceContext, BCcFinancialApprovalNumberSequenceEO> aNumberSequenceResolver,
				Function<BCcFinancialApprovalNumberSequenceEO, Integer> aCurrentNextNumberGetter,
				BiConsumer<BCcFinancialApprovalNumberSequenceEO, Integer> aNextNumberSetter,
				BiFunction<BCcFinancialApprovalNumberSequenceContext, String, String> aCodeFormatter) {
			super(aFetchSize, aNumberSize, aStrategy, aNumberSequenceResolver, aCurrentNextNumberGetter, aNextNumberSetter, aCodeFormatter);
		}
	}

	private static final class BCcFinancialApprovalNumberSequenceContext {
		private final BCcDataId marketMandantId;
		private final String marketCode;

		private final String mandantCode;
		private final Integer year;

		public BCcFinancialApprovalNumberSequenceContext(
				BCcDataId aMarketMandantId, String aMarketCode, String aMandantCode, Integer aYear) {
			marketMandantId = aMarketMandantId;
			marketCode = aMarketCode;
			mandantCode = aMandantCode;
			year = aYear;

		}

		/**
		 * @return the marketMandantId
		 */
		public BCcDataId getMarketMandantId() {
			return marketMandantId;
		}

		/**
		 * @return the marketCode
		 */
		public String getMarketCode() {
			return marketCode;
		}

		/**
		 * @return the mandantCode
		 */
		public String getMandantCode() {
			return mandantCode;
		}

		/**
		 * @return the year
		 */
		public Integer getYear() {
			return year;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}
			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}
			BCcFinancialApprovalNumberSequenceContext that = (BCcFinancialApprovalNumberSequenceContext) aO;
			return new EqualsBuilder().append(year, that.year).append(
					marketMandantId,
					that.marketMandantId).isEquals();
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(marketMandantId).append(year).toHashCode();
		}
	}

	private static class BCcUserNumberBusinessCodeGenerator
			extends BCcSimpleBusinessCodeGenerator<BCcUserNumberSequenceContext, BCcUserNumberSequenceEO> {

		/**
		 * @param aFetchSize fetch size
		 * @param aNumberSize number
		 * @param aStrategy strategy
		 * @param aNumberSequenceResolver number sequence resolver
		 * @param aCurrentNextNumberGetter current next
		 * @param aNextNumberSetter next number setter
		 * @param aCodeFormatter code formatter
		 */
		public BCcUserNumberBusinessCodeGenerator(
				int aFetchSize,
				int aNumberSize,
				BCiBusinessCodeGeneratorStrategy aStrategy,
				Function<BCcUserNumberSequenceContext, BCcUserNumberSequenceEO> aNumberSequenceResolver,
				Function<BCcUserNumberSequenceEO, Integer> aCurrentNextNumberGetter,
				BiConsumer<BCcUserNumberSequenceEO, Integer> aNextNumberSetter,
				BiFunction<BCcUserNumberSequenceContext, String, String> aCodeFormatter) {
			super(aFetchSize, aNumberSize, aStrategy, aNumberSequenceResolver, aCurrentNextNumberGetter, aNextNumberSetter, aCodeFormatter);
		}
	}

	private static final class BCcUserNumberSequenceContext {

		private BCcUserNumberSequenceContext() {
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}
			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}
			return true;
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).toHashCode();
		}

	}
}
