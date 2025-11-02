package com.bcpraha.prj.psafs.dal.dao.customer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEmployeeCertificateForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractEmployeeCertificateForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Customer contract employee certificate for grid criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.01.2018 8:06
 */
public class BCcCustomerContractEmployeeCertificateForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId customerId;

	private String custoemrContractEmployeeCertificateForGridEntityAlias;

	/**
	 * @param aCustomerId identifier of the customer
	 */
	public BCcCustomerContractEmployeeCertificateForGridCriteriaBuilder(BCcDataId aCustomerId) {
		customerId = aCustomerId;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		custoemrContractEmployeeCertificateForGridEntityAlias = resolveEntityAlias("ccecfge", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aBCcDataId) {

		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(
				BCcCustomerContractEmployeeCertificateForGridEO.class,
				custoemrContractEmployeeCertificateForGridEntityAlias);

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.CUSTOMER_ID),
				customerId));

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aDataId) {
		aCriteria.add(Restrictions.eq(
				resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ID),
				aDataId));
	}

	@Override
	protected ProjectionList buildProjectionList() {

		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.CERTIFICATE_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.CERTIFICATE_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.CUSTOMER_CONTRACT_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.CUSTOMER_CONTRACT_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.CUSTOMER_ID)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.CUSTOMER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.EMPLOYEE_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.EMPLOYEE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.STREET)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.STREET);
		projectionList.add(
				Projections.property(resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.STREET_NUMBER)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.STREET_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.CITY)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.CITY);
		projectionList.add(
				Projections.property(resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.ZIP)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.ZIP);
		projectionList.add(
				Projections.property(resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.GENERATED_AT)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.GENERATED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.GENERATED_BY_USER_NAME)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.GENERATED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.IS_USED)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.IS_USED);
		projectionList.add(
				Projections.property(resolvePropertyName(
						custoemrContractEmployeeCertificateForGridEntityAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.VALID_UNTIL)),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ITEM_OTO.VALID_UNTIL);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				custoemrContractEmployeeCertificateForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.CERTIFICATE_NUMBER)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				custoemrContractEmployeeCertificateForGridEntityAlias,
				BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_EO.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_ID)));
	}
}
