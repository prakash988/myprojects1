/**
 * Contract BrowseTab
 *
 * @author petr.darbujan
 * @since 20.03.2018
 */
Ext.define('PSAFS.view.contract.ContractBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsContractBrowseTab',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerContractItemOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractBrowseViewOTOModel',
		'PSAFS.view.contract.ContractBrowseTabController',
		'PSAFS.view.contract.ContractBrowseTabViewModel'
	],

	uses: [
		'PSAFS.view.customer.CustomerDetailTab'
	],

	viewModel: { type: 'psafsContractBrowseTabViewModel' },
	controller: /*  */ 'psafsContractBrowseTabController',

	title: PSAFS.i18n.text.customer.contract.title.CONTRACT,

	bbar: [
		'->',
		PSAFS.component.Button.createButtonDetail({
			handler: 'onBtnDetail',
			disabled: true,
			bind: {
				disabled: '{!selectedRecord}'
			}
		})
	],

	getCustomerDetailTabConfig: function () {
		return { xtype: 'psafsCustomerDetailTab' };
	},

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.customer.contract.CustomerContractBrowseViewOTOModel.metadata.customerContractListExportPermissionLevel.name
			},
			columns: function () {

				var getCol = BC.utils.ClassicGridUtils.getColumnByType,
					m = PSAFS.modelGen.customer.CustomerContractItemOTOModel.metadata;

				return [
					getCol({
						text: PSAFS.i18n.text.contract.grid.field.label.VALID_FROM,
						metadata: m.validSince
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CONTRACTVALIDUNTIL,
						metadata: m.validUntil
					}),
					getCol({
						text: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER,
						metadata: m.businessCustomerNumber
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.NAMEORCOMPANY,
						metadata: m.customerName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.keys.customer.field.label.CONTRACTTYPE,
						metadata: m.contractTypeName,
						cellTooltip: true,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							bind: {
								store: '{contractTypeNameStore}'
							},
							listConfig: {
								minWidth: 240
							},
							getSubmitValue: function () {

								var rawValue = this.getRawValue();
								return rawValue;
							}
						}
					}),
					getCol({
						text: PSAFS.i18n.text.dealer.grid.field.label.DEALERNUMBER,
						metadata: m.dealerNumber
					}),
					getCol({
						text: PSAFS.i18n.text.dealer.field.label.DEALERNAME,
						metadata: m.dealerName
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.KAMSALESAREA,
						metadata: m.kamSalesAreaName,
						filter: {
							xtype: 'bcKeyValueCombo',
							addEmptyValue: true,
							bind: {
								store: '{kamSalesAreaStore}'
							}
						}
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.DEALERSALESAREA,
						metadata: m.salesAreaName,
						filter: {
							xtype: 'bcKeyValueCombo',
							addEmptyValue: true,
							bind: {
								store: '{dealerSalesAreaStore}'
							}
						}
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
						metadata: m.responsibleSalesAreaKamUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.B2B_USER,
						metadata: m.responsibleSalesAreaB2bUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.STATE,
						metadata: m.contractState,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							bind: {
								store: '{statusStore}'
							}
						}
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.STATECHANGEDAT,
						metadata: m.contractStateChangedAt
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.STATECHANGEUSERNAME,
						metadata: m.contractStateChangedByUserName
					}),
					getCol({
						text: PSAFS.i18n.text.customer.contract.field.label.RESPONSIBLEUSERROLE,
						metadata: m.responsibleUserRole,
						cellTooltip: true,
						filter: {
							listConfig: {
								minWidth: 200
							}
						}
					}),
					getCol({
						text: PSAFS.i18n.text.customer.contract.grid.CARCOUNT,
						metadata: m.carCount
					}),
					getCol({
						text: PSAFS.i18n.text.customer.contract.field.label.CONTRACTEXTENSIONTYPE,
						metadata: m.contractExtensionType
					})
				];
			}
		}
	]
});
