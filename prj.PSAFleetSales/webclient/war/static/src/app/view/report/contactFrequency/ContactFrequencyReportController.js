/**
 * Customer Contact frequency report dialog controller
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.contactFrequency.ContactFrequencyReportController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsContactFrequencyReportController',

	requires: [
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.contact.report.ContactFrequencyReportFilterITOModel'
	],

	onCancel: function () {
		this.getView().hide();
	},

	onDlgShow: function () {
		this.initDialogData();
	},

	initDialogData: function () {
		/** @type PSAFS.contact.report.ContactFrequencyReportFilterITO */
		var dialogData;

		dialogData = BC.utils.RecordUtils.createNullTOByMetadata(PSAFS.modelGen.contact.report.ContactFrequencyReportFilterITOModel.metadata);

		dialogData[PSAFS.EnumMetadata.contact.ContactType.constants.PERSONALLY.name] = true;
		dialogData[PSAFS.EnumMetadata.contact.ContactType.constants.PERSONALLY_BY_DEALER.name] = true;
		dialogData.contactTargetType = PSAFS.EnumMetadata.contact.ContactTargetType.constants.CUSTOMER.name;
		dialogData.isDirectCustomerCare = true;
		dialogData.year = new Date().getFullYear();

		this.getViewModel().set('contactFrequencyData', dialogData);
	},

	createContactFrequencyReportFilterITO: function () {
		var vm = this.getViewModel(),
			/** @type PSAFS.contact.report.ContactFrequencyReportFilterITO */
			ito = vm.get('contactFrequencyData');

		ito.contactTypes = [];
		for (var property in PSAFS.EnumMetadata.contact.ContactType.constants) {
			if (ito[property] === true) {
				ito.contactTypes.push(property);
			}
		}

		ito = BC.utils.RecordUtils.getByTOMetadata(ito, PSAFS.modelGen.contact.report.ContactFrequencyReportFilterITOModel.metadata);
		ito['mandantContext'] = vm.get('mandantContext');

		return ito
	},

	onDirectCustomerCareComboDisable: function () {
		this.getViewModel().set('contactFrequencyData.customerClassificationId', null);
	},

	onClassificationComboDisable: function () {
		this.getViewModel().set('contactFrequencyData.isDirectCustomerCare', true);
	},

	onGenerate: function () {
		var me = this,
			params = this.createContactFrequencyReportFilterITO();

		BC.utils.ResourceUtils.generateAndDownloadDocument({
			refreshType: 'wait',
			context: { mandantContext: me.getViewModel().get('mandantContext') },
			requestConfig: {
				url: 'contact/generateContactFrequencyReport.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			},
			finishCallbackFn: function () {
				me.onCancel();
			}
		}, true);
	}
});