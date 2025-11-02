package com.bcpraha.prj.psafs.bl.core.protocol.validator.dealer;

import java.util.Collection;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessCompositeRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCcCommonProtocolBusinessRule;
import com.bcpraha.prj.psafs.bl.core.protocol.validator.BCiCommonProtocolBusinessRule;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCcAbstractProtocolDealerAccessBusinessRule}
 * </p>
 * <p>
 * Description: Protocol Dealer Access Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 18.02.2022 17:02
 */
public abstract class BCcAbstractProtocolDealerAccessBusinessRule<T> extends BCcCommonProtocolBusinessRule<T> implements BCiCommonProtocolBusinessRule<T> {

	@Override
	public BCnProtocolBusinessRuleType getRuleType() {
		return BCnProtocolBusinessRuleType.PROTOCOL_DEALER_ACCESS;
	}

	@Override
	public BCiProtocolBusinessCompositeRuleValidationResult validateRule(
			BCiSessionUser aSessionUser,
			T aValidatedEntity,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection) {

		validateSkippableBusinessRule(false, shouldSkip(aSkippedValidationCollection));

		BCcProtocolEO protocolEO = resolveProtocol(aValidatedEntity);

		BCiProtocolBusinessRuleValidationResult result = null;
		if (BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(protocolEO.getProtocolDealerAccessType())) {

			Collection<BCcProtocolDealerAccessEO> protocolDealerAccessCollection = protocolEO.getProtocolDealerAccessCollection();
			boolean particularDealerExists = protocolDealerAccessCollection.stream()
					.anyMatch(e -> !e.isDeleted() && e.isParticularDealer());

			if (!particularDealerExists) {
				result = createProtocolBusinessRuleValidationResult(
						false,
						false,
						BCsLocalizator.getText(BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_NOPARTICULARDEALERSELECTED));
			}
		}

		if (result == null) {
			result = createProtocolBusinessRuleValidationResult(true, false, null);
		}
		return createProtocolBusinessCompositeRuleValidationResult(result);
	}

	protected abstract BCcProtocolEO resolveProtocol(T aValidatedEntity);

}