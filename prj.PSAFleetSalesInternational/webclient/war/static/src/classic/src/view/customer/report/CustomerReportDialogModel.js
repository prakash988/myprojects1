/**
 * Customer Report Dialog View model
 *
 * @author bretislav.kindl
 * @since 31.05.2021
 */
Ext.define('PSAFS.view.customer.report.CustomerReportDialogModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerReportDialogModel',

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.modelGen.KeyValueOTOModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.customer.CustomerKeyValueOTOModel',
		'PSAFS.modelGen.customer.report.CustomerReportDocumentItemOTOModel'
	],

	stores: {
		reportDocumentListStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.customer.report.CustomerReportDocumentItemOTOModel',
			proxy: {
				type: 'memory'
			}
		},
		customerReportLeaserStore: {
			type: 'bcStore',
			url: 'customer/readAvailableCustomerReportLeaserList.json',
			model: 'PSAFS.modelGen.customer.CustomerKeyValueOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}'
				}
			}
		},

		languageListStore: {
			type: 'bcKeyValueStore',
			model: 'BC.modelGen.KeyValueOTOModel',
			proxy: {
				type: 'memory'
			}
		}
	},

	formulas: {
		customerReportGenerationBehaviour: {
			bind: {
				createPdfBtnDisabled: '{createPdfBtnDisabled}',
				customerReportGenerationPermissionLevel: '{customerReportGenerationPermissionLevel}'
			},
			get: function (data) {
				if (data.createPdfBtnDisabled) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else {
					return BC.utils.BehaviorUtils.behaviors[data.customerReportGenerationPermissionLevel];
				}
			}
		},
		customerReportDialogContainerHidden: {
			bind: {
				leaserLegalNameDialogSelect: '{leaserLegalNameDialogSelect}',
				customerLeaserFieldPermissionLevel: '{reportData.customerLeaserFieldPermissionLevel}'
			},
			get: function (data) {
				return (data.customerLeaserFieldPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name && data.leaserLegalNameDialogSelect === null);
			}
		},
		customerLeaserProtocolCarModelVersionReportBehaviour: {
			bind: {
				createLeaserFileDisabled: '{createLeaserFileDisabled}',
				customerLeaserProtocolCarModelVersionReportGenerationPermissionLevel: '{customerLeaserProtocolCarModelVersionReportGenerationPermissionLevel}'
			},
			get: function (data) {
				if (data.createLeaserFileDisabled) {
					return BC.utils.BehaviorUtils.getMergedPermissionRestrictedBehavior(data.customerLeaserProtocolCarModelVersionReportGenerationPermissionLevel, BC.utils.BehaviorUtils.behaviors.DISABLED);
				} else {
					return BC.utils.BehaviorUtils.behaviors[data.customerLeaserProtocolCarModelVersionReportGenerationPermissionLevel];
				}
			}
		}
	},

	data: {
		customerId: null,
		reportData: null,
		createPdfBtnDisabled: true,
		createLeaserFileDisabled: true,
		leaserLegalNameDialogSelect: null,
		customerReportGenerationPermissionLevel: null,
		customerReportType: null,
		customerReportPartList: null
	}
});