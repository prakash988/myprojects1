package com.bcpraha.prj.hdsm.bl.facade.reportarchiv;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.apache.commons.io.IOUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.prj.hdsm.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.hdsm.bl.core.system.BCiDocumentCore;
import com.bcpraha.prj.hdsm.dal.dao.reportarchiv.BCiReportArchivDAO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.eo.reportarchiv.BCcReportArchivEO;

/**
 * <p>
 * Title: {@link BCcReportArchivService}
 * </p>
 * <p>
 * Description: BCcReportArchivService
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 15.09.2020 12:10
 */
@Service
public class BCcReportArchivService {

	@Autowired
	private BCiReportArchivDAO reportArchivDAO;

	@Autowired
	private BCiDocumentCore documentCore;

	/**
	 * update all archive reports - set Creator to default value
	 */
	public void updateCreatorGeneratedReport() {

		List<BCcReportArchivEO> reportList = reportArchivDAO.getReportArchivListForUpdateCreator();

		for (BCcReportArchivEO report : reportList) {

			BCcDokumentEO document = documentCore.getDocument(report.getIdDokument());

			if (document.getErweiterung().toLowerCase().equals("xlsx")) {
				try {
					Workbook workbook;
					try (InputStream is = new ByteArrayInputStream(document.getDokDatei());
							ByteArrayInputStream bais = new ByteArrayInputStream(IOUtils.toByteArray(is))) {
						workbook = WorkbookFactory.create(bais);

						if (!BCsPoiReportUtils.isCommonCreator(workbook)) {
							BCsPoiReportUtils.setCreator(workbook);
							BCsPoiReportUtils.deleteModified(workbook);
						}
						else {
							workbook.close();
							continue;
						}
					}

					try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
						workbook.write(baos);
						document.setDokDatei(baos.toByteArray());
						this.documentCore.updateDocument(document);
						workbook.close();
					}
				}
				catch (IOException aE) {
					throw localizableException("Fehler beim Aktualisieren des Erstellers für den Archivbericht", BCnMessageType.ERROR);
				}
			}
		}
	}
}
