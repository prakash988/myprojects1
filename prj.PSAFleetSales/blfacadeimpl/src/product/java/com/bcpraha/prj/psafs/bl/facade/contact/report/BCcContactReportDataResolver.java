package com.bcpraha.prj.psafs.bl.facade.contact.report;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonReportDataResolver;
import com.bcpraha.prj.psafs.bl.facade.contact.BCcContactTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdContactReportCommonItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdContactReportContactParticipantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdContactReportContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdContactReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactReportCommonItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactReportContactParticipantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactReportContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactReportCommonItemOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.contact.BCiContactDAO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactParticipantEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;

/**
 * <p>
 * Title: {@link BCcContactReportDataResolver}
 * </p>
 * <p>
 * Description: Contact report data resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 9. 12. 2013 15:01:15
 * @version $Rev$
 */
@Component
public class BCcContactReportDataResolver extends BCcCommonReportDataResolver {

	@Autowired
	private BCcContactTOHelper contactTOHelper;

	/**
	 * Gets the contact report data
	 * 
	 * @param aSessionUser Session user
	 * @param aContactId Identifier of the contact
	 * @return the contact report data
	 */
	public BCiContactReportDataOTO getContactReportData(BCiSessionUser aSessionUser, BCcDataId aContactId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCcContactEO contactEO = contactDAO.getContact(aContactId, LockMode.NONE);

		List<BCiContactReportCommonItemOTO> contactTypeList = resolveContactTypeList(contactEO);
		List<BCiContactReportCommonItemOTO> contactCategoryList = resolveContactCategoryList(contactEO);
		List<BCiContactReportContactParticipantOTO> contactParticipantList = resolveContactParticipantList(contactEO);
		List<BCiContactReportContactProtocolItemOTO> contactProtocolList = resolveContactProtocolList(contactEO);

		BCiContactReportDataOTO contactReportDataOTO = contactTOHelper.fillContactReportDataOTO(
				new BCcgdContactReportDataOTO(),
				aSessionUser,
				contactEO,
				contactTypeList,
				contactCategoryList,
				contactParticipantList,
				contactProtocolList);

		return contactReportDataOTO;
	}

	/**
	 * Resolves list of contact types
	 * 
	 * @param aContactEO The contact data
	 * @return the list of contact types
	 */
	private List<BCiContactReportCommonItemOTO> resolveContactTypeList(BCcContactEO aContactEO) {

		List<BCiContactReportCommonItemOTO> contactTypeList = new ArrayList<>();
		for (BCnContactType contactType : BCnContactType.values()) {

			String itemName = BCsLocalizator.getText(contactType.getLocalizationKey());
			boolean selected = BCsObjectUtils.objectsEqual(contactType, aContactEO.getContactType());

			BCigdContactReportCommonItemOTO contactTypeItemOTO = contactTOHelper.fillContactReportCommonItemOTO(
					new BCcgdContactReportCommonItemOTO(),
					itemName,
					selected);
			contactTypeList.add(contactTypeItemOTO);
		}

		return contactTypeList;
	}

	/**
	 * Resolves list of contact categories
	 * 
	 * @param aContactEO The contact data
	 * @return the list of contact categories
	 */
	private List<BCiContactReportCommonItemOTO> resolveContactCategoryList(BCcContactEO aContactEO) {

		BCiContactDAO contactDAO = getDaoManager().getContactDAO();
		List<BCcContactCategoryEO> availableContactCategoryList = contactDAO.getContactCategoryList(
				aContactEO.getMandantId(),
				aContactEO.getContactTargetType());

		List<BCiContactReportCommonItemOTO> contactCategoryList = new ArrayList<>();
		for (BCcContactCategoryEO contactCategoryEO : availableContactCategoryList) {

			String itemName = contactCategoryEO.getContactCategoryName();
			boolean selected = BCsObjectUtils.objectsEqual(contactCategoryEO, aContactEO.getContactCategory());

			BCigdContactReportCommonItemOTO contactCategoryItemOTO = contactTOHelper.fillContactReportCommonItemOTO(
					new BCcgdContactReportCommonItemOTO(),
					itemName,
					selected);
			contactCategoryList.add(contactCategoryItemOTO);
		}

		return contactCategoryList;
	}

	/**
	 * Resolves list of the contact participants
	 * 
	 * @param aContactEO The contact data
	 * @return the list of contact categories
	 */
	private List<BCiContactReportContactParticipantOTO> resolveContactParticipantList(BCcContactEO aContactEO) {

		BCcCustomerEO customerEO = aContactEO.getCustomer();
		if (customerEO == null) {
			throw new IllegalArgumentException("Unsupported contact target type!");
		}
		Collection<BCcContactParticipantEO> contactParticipantCollection = aContactEO.getContactParticipantCollection();

		List<BCiContactReportContactParticipantOTO> contactParticipantList = new ArrayList<>();

		Collection<BCcCustomerPersonEO> customerPersonCollection = customerEO.getCustomerPersonCollection();

		Set<BCcCustomerPersonEO> customerPersonSet = new HashSet<>(contactParticipantCollection.size());
		for (BCcContactParticipantEO contactParticipantEO : contactParticipantCollection) {
			customerPersonSet.add(contactParticipantEO.getCustomerPerson());
		}

		for (BCcCustomerPersonEO customerPersonEO : customerPersonCollection) {
			boolean participating = customerPersonSet.contains(customerPersonEO);

			if (participating || customerPersonEO.isActive()) {
				BCiContactReportContactParticipantOTO contactParticipantOTO = contactTOHelper.fillContactReportContactParticipantOTO(
						new BCcgdContactReportContactParticipantOTO(),
						customerPersonEO,
						participating);
				contactParticipantList.add(contactParticipantOTO);
			}
		}

		return contactParticipantList;
	}

	/**
	 * Resolves the list of contact protocols
	 * 
	 * @param aContactEO Contact data
	 * @return the list of contact protocols
	 */
	private List<BCiContactReportContactProtocolItemOTO> resolveContactProtocolList(BCcContactEO aContactEO) {

		Collection<BCcContactProtocolEO> contactProtocolCollection = aContactEO.getContactProtocolCollection();

		List<BCiContactReportContactProtocolItemOTO> contactProtocolList = new ArrayList<>(
				contactProtocolCollection.size());
		for (BCcContactProtocolEO contactProtocolEO : contactProtocolCollection) {
			BCiContactReportContactProtocolItemOTO contactProtocolItemOTO = contactTOHelper.fillContactReportContactProtocolItemOTO(
					new BCcgdContactReportContactProtocolItemOTO(),
					contactProtocolEO);
			contactProtocolList.add(contactProtocolItemOTO);
		}

		return contactProtocolList;
	}

}
