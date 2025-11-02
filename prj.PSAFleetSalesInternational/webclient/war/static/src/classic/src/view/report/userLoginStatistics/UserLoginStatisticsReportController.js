/**
 * Customer Contact frequency report dialog controller
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.userLoginStatistics.UserLoginStatisticsReportController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsUserLoginStatisticsReportController',

	requires: [
		'BC.i18n',
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.modelGen.admin.report.UserLoginStatisticsReportFilterITOModel'
	],

	onDlgShow: function(){
		var	vm = this.getViewModel(),
			view = this.getView();

		this.initDialogData();
		view.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/readUserRoleFirstLoginDate.json',
				params: {userRole: BC.User.userRole.id},
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success && result.data) {
					vm.set('loginStatisticsData.dateFrom', result.data.firstLoginDate);
					vm.set('minDateFrom', result.data.firstLoginDate);
				}
				view.setLoading(false);
			})
			.done();
	},

	onAfterRender: function () {
		BC.utils.DateUtils.createDateFieldValidationDependency(this.lookupReference('dateFrom'), this.lookupReference('dateTo'));
	},

	initDialogData: function(){
		this.getStore('kamStore').load();

		/** @type PSAFS.admin.report.UserLoginStatisticsReportFilterITO */
		var loginStatisticsData =  BC.utils.RecordUtils.createNullTOByMetadata(PSAFS.modelGen.admin.report.UserLoginStatisticsReportFilterITOModel.metadata);

		loginStatisticsData.onlyActiveUsers = true;
		loginStatisticsData.atLeastOneAction = true;
		loginStatisticsData.dateTo = new Date();

		this.getViewModel().set('loginStatisticsData', loginStatisticsData);
		this.getViewModel().set('maxDateTo', new Date());

	},

	onGenerate: function () {
		var me = this,
			params = this.creatUserLoginStatisticsReportFilterITO();

		BC.utils.ResourceUtils.generateAndDownloadFile({
			refreshType: 'wait',
			context: { mandantContext: me.getViewModel().get('mandantContext') },
			requestConfig: {
				url: 'admin/generateUserLoginStatisticsReport.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			},
			finishCallbackFn: function () {
				me.getView().hide();
			}
		}, true);
	},

	/**
	 * @returns {PSAFS.admin.report.UserLoginStatisticsReportFilterITO}
	 */
	creatUserLoginStatisticsReportFilterITO: function () {
		var	loginStatisticsData = this.getViewModel().get('loginStatisticsData'),
			/** @type PSAFS.admin.report.UserLoginStatisticsReportFilterITO */
			ito = BC.utils.RecordUtils.getByTOMetadata(loginStatisticsData, PSAFS.modelGen.admin.report.UserLoginStatisticsReportFilterITOModel.metadata);

		ito['mandantContext'] = BC.User.mandantContext;
		return ito
	},

	onCancel: function () {
		this.getView().hide();
	}
});