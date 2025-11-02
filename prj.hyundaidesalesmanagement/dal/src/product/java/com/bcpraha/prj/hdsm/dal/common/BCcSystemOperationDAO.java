package com.bcpraha.prj.hdsm.dal.common;

import java.sql.Types;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.spring.orm.hibernate.BCcAbstractCommonDAO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcSystemOperationDAO}
 * </p>
 * <p>
 * Description: Methods for user handling during app initialization and special system operations.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.krcmar
 * @version $Rev: 10273 $
 * @date 20.5.2010 14:29:45
 */
@Repository
public class BCcSystemOperationDAO extends BCcAbstractCommonDAO implements BCiSystemOperationDAO {


	// static int TEST_COUNTER = 100;

	@Autowired
	@Qualifier("dataSource")
	private DataSource dataSource;

	@Override
	public void loginUserToTemporaryTable(final Long aIdBenutzer) {

		/*
		Execute the following statement:

				if (object_id('tempdb.dbo.#TT_CURRENT_SESSION') IS NULL)
						begin
								create table #TT_CURRENT_SESSION (ID_BENUTZER int)

								insert into #TT_CURRENT_SESSION
								values (100) -- PARAMETER
						end
				else
						begin
								update #TT_CURRENT_SESSION
								set ID_BENUTZER = 100 -- PARAMETER
						end
		*/

//
//    We wanted to to login information about the current user in the temporary table here AND THEN READ FROM TRIGGERS.
//    But the triggers are not able to read it. So currently we set the user in in the BCcCommonInterceptor and the triggers aet only the time.
      /* LPTASK ladislav.nagy 07.05.2019 10:17  Analyse why the triggers do not see the temporary table.*/
//
//    ----- BEGIN -----
//		String PARAMETER_ID_BENUTER = "ID_BENUTZER";
//
//		StringBuilder sb = new StringBuilder()
//				.append("if (object_id('tempdb.dbo.#TT_CURRENT_SESSION') IS NULL)")
//				.append("  begin ")
//				.append("     create table #TT_CURRENT_SESSION (ID_BENUTZER int)")
//				.append("     		insert into #TT_CURRENT_SESSION")
//				.append("     		values (:").append(PARAMETER_ID_BENUTER).append(")")
//				.append("  end ")
//				.append("else")
//				.append("  begin")
//				.append("    update #TT_CURRENT_SESSION")
//				.append("    set ID_BENUTZER = :").append(PARAMETER_ID_BENUTER)
//				.append("  end ")
//				//.append("update BENUTZER set CHANGE_USER = "+new Integer(TEST_COUNTER++)+" where ID_BENUTZER = 16");
//        // special condition only to ensure that the statement cannot be prepared and we can see in the log what was executed
//
//		Query query = this.currentSession().createNativeQuery(sb.toString());
//		query.setParameter(PARAMETER_ID_BENUTER, aIdBenutzer);
//		query.executeUpdate();
//    ----- END -----


//		BCiStoredProcedure storeProc = new BCcStoredProcedure(dataSource, "UP_DB_BENUTZER_ANMELDUNG");
//
//		Map<String, Object> params = new HashMap<>();
//		storeProc.registerInParameter("p_PARID_BENUTZER", Types.BIGINT);
//		params.put("p_PARID_BENUTZER", aIdBenutzer);
//
//		storeProc.executeProcedure(params);
	}

	/* LPTASK ladislav.nagy 25.04.2019 19:31 this method is in HMD already implemented in BCiCurrentBenutzerProvider. */
//	@Override
//	public BCcBenutzerEO getBenutzer(Long aIdBenutzer) {
//		return this.getSafeHibernateTemplate().load(BCcBenutzerEO.class, aIdBenutzer);
//	}
}
