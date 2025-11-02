package com.bcpraha.prj.hdsm.dal.system;

import static com.bcpraha.common.util.common.BCsExceptionFactory.illegalArgumentException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.orm.hibernate.BCcAbstractCommonCriteriaDAO;
import com.bcpraha.common.spring.orm.hibernate.BCcAbstractCommonDAO;
import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.common.util.common.BCsFileUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.resource.BCnResourceDataFormatType;
import com.bcpraha.prj.hdsm.common.to.system.BCiDokumentInfoITO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcDokumentDAO}
 * </p>
 * <p>
 * Description: Implementation of document data access object
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author martin.krcmar
 * @date 17.12.2010 13:43:29
 * @version $Rev$
 */
@Repository
public class BCcDokumentDAO extends BCcAbstractCommonCriteriaDAO implements BCiDokumentDAO {

	@Override
	public Long insertTemporalDocument(final BCiDokumentInfoITO aDocument) {
		MultipartFile file = aDocument.getDokument();
		String fileExtension = BCsFileUtils.getFileExtension(file.getOriginalFilename());

		if (StringUtils.isEmpty(fileExtension)) {
			throw localizableException(BCsLocalizator.getText(BCrgHDSMBundle.SYSTEM_ENUM_DOCUMENT_DOUKEMNTNAMEEMPTY), null, BCnMessageType.WARNING);
		}

		try {
			return insertTemporalDocument(
					file.getBytes(),
					Calendar.getInstance().getTime(),
					fileExtension,
					BCnResourceDataFormatType.BINARY.getItemCode(),
					BCsFileUtils.getFileName(file.getOriginalFilename()),
					true);
		}
		catch (IOException e) {
			throw illegalArgumentException("The file has no data or is corrupted.", e);
		}
	}

	/**
	 * @param aFile file to be inserted
	 * @param aDate date of the document
	 * @param aExtension document extension
	 * @param aName document name
	 * @param aIsTemp true if the document is temporal
	 * @return Id of the inserted document
	 */
	private Long insertTemporalDocument(
			final byte[] aFile,
			final Date aDate,
			final String aExtension,
			final String aName,
			final String compressionType,
			final Boolean aIsTemp) {
		BCcDokumentEO documentEO = new BCcDokumentEO();

		documentEO.setDokDatei(aFile);
		documentEO.setDokDatum(aDate);
		documentEO.setErweiterung(aExtension);
		documentEO.setDokName(aName);
		documentEO.setKompressionTyp(compressionType);
		documentEO.setIstTemporal(aIsTemp);

		Long id = (Long) this.getHibernateTemplate().save(documentEO);

		return id;
	}

	@Override
	public BCcDokumentEO getDocument(final Long aDocumentId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDokumentEO.class);
		criteria.add(Restrictions.idEq(aDocumentId));

		BCcDokumentEO document = this.findUniqueResult(criteria);
		return document;
	}

	@Override
	public void updateDocument(final BCcDokumentEO aDocument) {
		this.getHibernateTemplate().saveOrUpdate(aDocument);

		deleteOldTmpDocuments();
	}

	/**
	 * Delete temporal documents that are older than 24 hours
	 */
	private void deleteOldTmpDocuments() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDokumentEO.class);
		Date now = new Date();
		Date yesterday = BCsDateUtils.addHours(now, (int) (BCsDateUtils.HOURS_PER_DAY * (-1)));

		criteria.add(Restrictions.lt(BCcgEOMetadata.DOKUMENT_EO.CREATE_DATE, yesterday));
		criteria.add(Restrictions.eq(BCcgEOMetadata.DOKUMENT_EO.IST_TEMPORAL, true));

		List<BCcDokumentEO> documentList = this.findAll(criteria);
		for (BCcDokumentEO dokumentEO : documentList) {
			// if we use getHibernateTemplate().delete(dokumentEO) Hibernate makes a test for version. But
			// it can happen the same old temporal document has to be deleted by two users. In such case
			// the first user should delete the document and the second user should get no error message.
			// From this reason we use the pure SQL to delete without any version checks.
			String hql = "delete from {h-schema}" + BCcgDbMetadata.DOKUMENT_ENTITY.ENTITY_NAME + " where "
					+ BCcgDbMetadata.DOKUMENT_ENTITY.ID_DOKUMENT__NAME + " = :" + BCcgDbMetadata.DOKUMENT_ENTITY.ID_DOKUMENT__NAME;
			this.currentSession().createSQLQuery(hql).setLong(BCcgDbMetadata.DOKUMENT_ENTITY.ID_DOKUMENT__NAME, dokumentEO.getIdDokument()).executeUpdate();
		}
	}

	@Override
	public Long insertDocument(final BCiDocumentITO aDocumentITO) {
		Long result = insertTemporalDocument(
				aDocumentITO.getDocumentData(),
				aDocumentITO.getCreateDate(),
				aDocumentITO.getDocumentExtension(),
				aDocumentITO.getDocumentName(),
				BCnResourceDataFormatType.BINARY.getItemCode(), // TODO rlipka
				aDocumentITO.isTemporary());

		deleteOldTmpDocuments();
		this.getHibernateTemplate().flush();

		return result;
	}

	@Override
	public Long insertDocument(final BCcDokumentEO aDocumentEntity) {
		Long result = insertTemporalDocument(
				aDocumentEntity.getDokDatei(),
				aDocumentEntity.getCreateDate(),
				aDocumentEntity.getErweiterung(),
				aDocumentEntity.getDokName(),
				aDocumentEntity.getKompressionTyp(),
				aDocumentEntity.getIstTemporal());

		deleteOldTmpDocuments();
		this.getHibernateTemplate().flush();

		return result;
	}

}
