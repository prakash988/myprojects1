/**
 * Customer Contact frequency report dialog viewModel
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.userLoginStatistics.UserLoginStatisticsReportViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsUserLoginStatisticsReportViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'PSAFS.i18n'
	],

	stores: {
		kamStore: {
		    type: 'bcKeyValueStore',
			url: 'admin/readAllVisibleUserRoles.json',
			proxy: {
				extraParams: {
					mandantContext: BC.User.mandantContext
				}
			},
			addEmptyValue: true,
			emptyValueText: PSAFS.i18n.text.common.text.ALL
        }
    },

    data: {
		loginStatisticsData: {}
	}
});