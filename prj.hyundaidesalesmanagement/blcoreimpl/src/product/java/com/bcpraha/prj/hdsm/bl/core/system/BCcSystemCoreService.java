package com.bcpraha.prj.hdsm.bl.core.system;

import java.util.Date;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcSystemCoreService}
 * </p>
 * <p>
 * Description: System core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 3570 $
 * @date 16.3.2013 21:00:27
 */
@Service
public class BCcSystemCoreService extends BCcCommonCoreService implements BCiSystemCoreService {

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void cleanDatabase(int aTemporaryDataMaxAge) {

		Date createEndDate = resolveCreateEndDate(aTemporaryDataMaxAge);

		cleanTemporaryDocuments(createEndDate);
	}

	/**
	 * Clean old temporary documents
	 *
	 * @param aCreateEndDate The end date filter
	 */
	private void cleanTemporaryDocuments(Date aCreateEndDate) {

		BCiDaoManager daoManager = getDaoManager();
//		BCiDokumentDAO resourceDAO = daoManager.getDokumentDAO();
		/* HPTASK Stefan Felber 21.10 09:02:41 What is this? Investigate whether we need that - then either remove the method or implement.  */
//		List<BCcDokumentEO> documentList = resourceDAO.getDocumentList(null, aCreateEndDate, null, true);
//		for (BCcDocumentEO documentEO : documentList) {
//			resourceDAO.deleteDocument(documentEO);
//		}
	}


	/**
	 * Resolves "create" end date
	 *
	 * @param aTemporaryDataMaxAge Max age in hours when the temporary data are stored in the database
	 * @return "create" end date
	 */
	private Date resolveCreateEndDate(int aTemporaryDataMaxAge) {
		Date endDate = BCsDateTimeUtils.createCurrentDate();
		endDate = BCsDateTimeUtils.add(endDate, -BCsDateTimeUtils.MILLISECONDS_PER_HOUR * aTemporaryDataMaxAge);
		return endDate;
	}

}
