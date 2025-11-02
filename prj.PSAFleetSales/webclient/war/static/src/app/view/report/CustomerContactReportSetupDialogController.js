/**
 * Customer Contact report dialog controller
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.CustomerContactReportSetupDialogController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerContactReportSetupDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.modelGen.contact.report.CustomerContactReportFilterITOModel'
	],

	uses: [
		'PSAFS.EnumMetadata'
	],

	onAfterRender: function () {
		BC.utils.DateUtils.createDateFieldValidationDependency(this.lookupReference('dateFrom'), this.lookupReference('dateTo'));
	},

	onCancel: function () {
		this.getView().hide();
	},

	onDlgShow: function () {
		this.initDialogData();
	},

	initDialogData: function () {
		/** @type PSAFS.contact.report.CustomerContactReportFilterITO */
		var dialogData = BC.utils.RecordUtils.createNullTOByMetadata(PSAFS.modelGen.contact.report.CustomerContactReportFilterITOModel.metadata);
		dialogData.isDirectCustomerCare = true;
		dialogData[PSAFS.EnumMetadata.contact.ContactType.constants.PERSONALLY.name] = true;
		dialogData[PSAFS.EnumMetadata.contact.ContactType.constants.PERSONALLY_BY_DEALER.name] = true;
		this.getViewModel().set('dialogData', dialogData);
	},

	/**
	 * @returns {PSAFS.contact.report.CustomerContactReportFilterITO}
	 */
	createCustomerContactReportFilterITO: function () {
		var dialogData = this.getViewModel().get('dialogData'),
			/** @type PSAFS.contact.report.CustomerContactReportFilterITO */
			r;

		r = BC.utils.RecordUtils.getByTOMetadata(dialogData, PSAFS.modelGen.contact.report.CustomerContactReportFilterITOModel.metadata);
		r.contactTypes = [];
		for (var property in PSAFS.EnumMetadata.contact.ContactType.constants) {
			if (dialogData[property] === true) {
				r.contactTypes.push(property);
			}
		}

		r['mandantContext'] = this.getViewModel().get('mandantContext'); 

		return r;
	},

	onGenerate: function () {
		var me = this,
			params = this.createCustomerContactReportFilterITO();

		BC.utils.ResourceUtils.generateAndDownloadDocument({
			refreshType: 'wait',
			context: { mandantContext: me.getViewModel().get('mandantContext') },
			requestConfig: {
				url: 'contact/generateCustomerContactReport.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			},
			finishCallbackFn: function () {
				me.onCancel();
			}
		}, true);
	}
});