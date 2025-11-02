/**
 * Customer Contact frequency report dialog controller
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.customerContactFrequency.CustomerContactFrequencyReportDialogController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerContactFrequencyReportDialogController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.contact.report.ContactFrequencyPerCustomerReportFilterITOModel'
	],

	onCancel: function () {
		this.getView().hide();
	},

	onDlgShow: function () {
		this.initDialogData();
	},

	initDialogData: function () {
		/** @type PSAFS.contact.report.ContactFrequencyPerCustomerReportFilterITO */
		var dialogData = BC.utils.RecordUtils.createNullTOByMetadata(PSAFS.modelGen.contact.report.ContactFrequencyPerCustomerReportFilterITOModel.metadata);
		dialogData.isDirectCustomerCare = true;
		dialogData[PSAFS.EnumMetadata.contact.ContactType.constants.PERSONALLY.name] = true;
		dialogData[PSAFS.EnumMetadata.contact.ContactType.constants.PERSONALLY_BY_DEALER.name] = true;
		dialogData.isDirectCustomerCare = true;
		dialogData.vehicleCountComparisonOperator = BC.EnumMetadata.comparisonOperator.constants.GREATER_THAN_OR_EQUALS.name;
		dialogData.carBonusApplicationCountComparisonOperator = BC.EnumMetadata.comparisonOperator.constants.GREATER_THAN_OR_EQUALS.name;
		dialogData.year = new Date().getFullYear();
		this.getViewModel().set('customerContactFrequencyData', dialogData);
	},

	createContactFrequencyPerCustomerReportFilterITO: function () {
		var vm = this.getViewModel(),
			/** @type PSAFS.contact.report.ContactFrequencyPerCustomerReportFilterITO */
			ito = vm.get('customerContactFrequencyData');

		ito.contactTypes = [];
		for (var property in PSAFS.EnumMetadata.contact.ContactType.constants) {
			if (ito[property] === true) {
				ito.contactTypes.push(property);
			}
		}

		ito = BC.utils.RecordUtils.getByTOMetadata(ito, PSAFS.modelGen.contact.report.ContactFrequencyPerCustomerReportFilterITOModel.metadata);
		ito['mandantContext'] = vm.get('mandantContext');

		return ito
	},

	onGenerate: function () {
		var me = this,
			params = this.createContactFrequencyPerCustomerReportFilterITO();

		BC.utils.ResourceUtils.generateAndDownloadDocument({
			refreshType: 'wait',
			context: { mandantContext: me.getViewModel().get('mandantContext') },
			requestConfig: {
				url: 'contact/generateContactFrequencyPerCustomerReport.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			},
			finishCallbackFn: function () {
				me.getView().hide();
			}
		}, true);
	}
});