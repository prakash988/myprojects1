package com.bcpraha.prj.psafs.bl.core.bonus.sales;

import java.util.Collections;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusTripartiteSalesInclusionType;
import com.bcpraha.prj.psafs.bl.core.bonus.BCnBonusSaleEvaluationResultType;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCcBonusRecipientCondition}
 * </p>
 * <p>
 * Description: Bonus protocol condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.03.2022 16:44
 */
public class BCcBonusRecipientCondition implements BCiBonusCondition {

	private final BCnBonusRecipientType recipientType;
	private final Set<BCcDataId> customerIdSet;
	private final Set<BCcDataId> protocolIdSet;
	private final Set<BCcDataId> leaserProtocolIdSet;
	private final BCnBonusTripartiteSalesInclusionType tripartiteSalesInclusionType;

	/**
	 * @param aBonusEO bonus EO
	 */
	public BCcBonusRecipientCondition(BCcBonusEO aBonusEO) {
		recipientType = aBonusEO.getBonusRecipientType();
		customerIdSet = aBonusEO.getBonusCustomerCollection().stream()
				.filter(e -> !BCnBonusRecipientType.BROKER.equals(aBonusEO.getBonusRecipientType()) || !e.isBonusRecipient())
				.map(e -> e.getCustomer().getCustomerId())
				.collect(Collectors.toSet());
		tripartiteSalesInclusionType = aBonusEO.getTripartiteSalesInclusionType();
		protocolIdSet = Collections.unmodifiableSet(initProtocols(aBonusEO));
		leaserProtocolIdSet = Collections.unmodifiableSet(initCountedProtocols(aBonusEO));
	}

	private Set<BCcDataId> initProtocols(BCcBonusEO aBonusEO) {
		Set<BCcDataId> protocolIdSet = aBonusEO.getBonusProtocolCollection().stream()
				.map(e -> e.getProtocol().getProtocolId())
				.collect(Collectors.toSet());
		return protocolIdSet;
	}

	protected Set<BCcDataId> initCountedProtocols(BCcBonusEO aBonusEO) {
		if (aBonusEO.getTripartiteSalesInclusionType() == null) {
			return Collections.emptySet();
		}
		Set<BCcDataId> protocolIdSet = aBonusEO.getBonusCustomerCollection().stream()
				.filter(e -> !BCnBonusRecipientType.BROKER.equals(aBonusEO.getBonusRecipientType()) || !e.isBonusRecipient())
				.map(BCcBonusCustomerEO::getCustomer)
				.flatMap(e -> e.getLeaserCustomerCollection().stream().filter(i -> !i.isDeleted()))
				.flatMap(e -> e.getProtocolLeaserCollection().stream())
				.filter(e -> !e.isDeleted())
				.map(e -> e.getProtocol().getProtocolId())
				.collect(Collectors.toSet());
		return protocolIdSet;
	}

	@Override
	public BCnBonusSaleEvaluationResultType evaluateCondition(BCcSaleEO aSaleEO, Date aReferenceDate) {
		BCcProtocolEO protocolEO = aSaleEO.getEffectiveProtocol();
		if (protocolEO == null) {
			return BCnBonusSaleEvaluationResultType.INVALID;
		}

		/* HPTASK simon.kohout 03.04.2022 12:44 effective customer check? */
		if (this.protocolIdSet.contains(protocolEO.getProtocolId())) {
			return BCnBonusSaleEvaluationResultType.VALID;
		}

		BCcCustomerEO leaserCustomerEO = aSaleEO.getEffectiveLeaserCustomer();
		if (BCnBonusRecipientType.LEASER.equals(this.recipientType) && this.tripartiteSalesInclusionType != null && leaserCustomerEO != null) {
			if (customerIdSet.contains(leaserCustomerEO.getCustomerId()) && this.leaserProtocolIdSet.contains(protocolEO.getProtocolId())) {
				return BCnBonusTripartiteSalesInclusionType.PAID.equals(this.tripartiteSalesInclusionType)
						? BCnBonusSaleEvaluationResultType.VALID
						: BCnBonusSaleEvaluationResultType.COUNTED;
			}
		}

		return BCnBonusSaleEvaluationResultType.INVALID;
	}
}
