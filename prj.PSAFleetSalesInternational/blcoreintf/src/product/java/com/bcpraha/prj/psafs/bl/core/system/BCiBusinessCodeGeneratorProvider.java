package com.bcpraha.prj.psafs.bl.core.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;

/**
 * <p>
 * Title: {@link BCiBusinessCodeGeneratorProvider}
 * </p>
 * <p>
 * Description: Business code generator core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.08.2023 14:58
 */
public interface BCiBusinessCodeGeneratorProvider {

	/* Car model generators */
	/**
	 * Generates car model code
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarModelType car model type
	 * @param aYear year
	 * @return code
	 */
	String generateCarModelCode(BCcDataId aMarketMandantId, BCnCarModelType aCarModelType, Integer aYear);

	/**
	 * Generates car model code
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarModelSetType car model type
	 * @param aYear year
	 * @return code
	 */
	String generateCarModelSetCode(BCcDataId aMarketMandantId, BCnCarModelType aCarModelSetType, Integer aYear);

	/* Customer generators */

	/**
	 * Generates the business customer number
	 *
	 * @param aMarketId The identifier of the market
	 * @return generated business customer number
	 */
	String generateCustomerCode(BCcDataId aMarketId);

	/**
	 * Generates customer payment term approval code
	 *
	 * @param aMarketId market
	 * @param aYear year
	 * @return the financial approval code
	 */
	String generateCustomerPaymentTermApprovalCode(BCcDataId aMarketId, Integer aYear);


	/* Protocol generators */

	/**
	 * Generates protocol code
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @param aMonth month (1-12)
	 * @return code
	 */
	String generateProtocolCode(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth);

	/**
	 * Generates protocol car model code
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @param aMonth month (1-12)
	 * @return code
	 */
	String generateProtocolCarModelCode(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth);

	/**
	 * Generates protocol request code
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @param aMonth month (1-12)
	 * @return the protocol request code
	 */
	String generateProtocolRequestCode(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth);

	/**
	 * Generates protocol request car model code
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @param aMonth month (1-12)
	 * @return the protocol request car model code
	 */
	String generateProtocolRequestCarModelCode(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth);

	/**
	 * Generates protocol base condition code
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @return the protocol base condition code
	 */
	String generateProtocolBaseConditionCode(BCcDataId aMarketMandantId, Integer aYear);

	/**
	 * Generates protocol type code
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @return the protocol type code
	 */
	String generateProtocolTypeCode(BCcDataId aMarketMandantId, Integer aYear);

	/**
	 * Generates scoring group code
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @return the scoring group code
	 */
	String generateScoringGroupCode(BCcDataId aMarketMandantId, Integer aYear);

	/* Sub sub channel generators */
	/**
	 * Generates sub sub channel code
	 *
	 * @param aMarketId market Id
	 * @return the sub sub channel code
	 */
	String generateSubSubChannelCode(BCcDataId aMarketId);

	/* Bonus generators */

	/**
	 * Generates bonus code
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @param aMonth month (1-12)
	 * @return the bonus code
	 */
	String generateBonusCode(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth);

	/**
	 * Generates bonus car model code
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @param aMonth month (1-12)
	 * @return the bonus car model code
	 */
	String generateBonusCarModelCode(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth);

	/**
	 * Generates bonus customer code
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @param aMonth month (1-12)
	 * @return the bonus customer code
	 */
	String generateBonusCustomerCode(BCcDataId aMarketMandantId, Integer aYear, Integer aMonth);

	/* Financial approval generators */

	/**
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @return the financial approval code
	 */
	String generateFinancialApprovalCode(BCcDataId aMarketMandantId, Integer aYear);

	/**
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @return the financial approval authorisation
	 */
	String generateFinancialApprovalAuthorizationCode(BCcDataId aMarketMandantId, Integer aYear);

	/**
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @return the financial approval type code
	 */
	String generateFinancialApprovalTypeCode(BCcDataId aMarketMandantId, Integer aYear);

	/* User generators */

	/**
	 * Generates user code
	 *
	 * @return the user code
	 */
	String generateUserCode();

}
