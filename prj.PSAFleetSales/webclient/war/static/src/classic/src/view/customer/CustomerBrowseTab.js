/**
 * CustomerBrowseTab
 *
 * @author Sreeraj Rajappan
 * @since 27-11-2017
 */
Ext.define('PSAFS.view.customer.CustomerBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCustomerBrowseTab',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'Ext.form.RadioGroup',
		'Ext.toolbar.Fill',
		'PSAFS.EnumMetadata',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerBrowseViewOTOModel',
		'PSAFS.modelGen.customer.CustomerItemOTOModel',
		'PSAFS.view.customer.CustomerBrowseTabController',
		'PSAFS.view.customer.CustomerBrowseTabViewModel',
		'PSAFS.view.customer.CustomerDetailTab',
		'PSAFS.view.customer.NewCustomerWizard'
	],

	uses: [
		'BC.utils.ClassicGridUtils',
		'PSAFS.view.dealer.DealerDetailTab'
	],

	viewModel: { type: 'psafsCustomerBrowseTabViewModel' },
	controller: /*  */ 'psafsCustomerBrowseTabController',

	getCustomerDetailTabConfig: function () {
		return { xtype: 'psafsCustomerDetailTab' };
	},

	getDealerDetailTabConfig: function () {
		return { xtype: 'psafsDealerDetailTab' };
	},

	title: PSAFS.i18n.text.customer.title.CUSTOMERS,

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonNew({
			text: PSAFS.i18n.text.customer.btn.CREATECUSTOMER,
			handler: 'onNewCustomer',
			modeBehavior: null,
			bind: {
				behavior: '{btnNewCustomerBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonDetail({
			handler: 'onBtnDetail',
			bind: {
				disabled: '{!selectedRecord}'
			}
		})
	],

	lazyItems: [
		{
			xtype: 'bcFormDialogWindow',
			title: PSAFS.i18n.text.customer.dlg.title.NEWCUSTOMER,
			useDefaultPadding: true,
			lazyConfigName: 'newCustomerDialog',
			listeners: {
				dialogok: 'onNewCustomerDialogOk'
			},
			width: 420,
			height: 150,
			modal: true,
			form: {
				buttons: [
					PSAFS.component.Button.createButtonOk({
						handler: function () {
							var v = this.up('bcFormDialogWindow');
							v.fireEvent('dialogok', v.getForm().getValues());
							v.hide();
						},
						highlight: true,
						formBind: true
					}),
					PSAFS.component.Button.createButtonCancel({
						handler: function (button) {
							button.up('bcDialogWindow').hide();
						}
					})
				],
				items: [
					{
						xtype: 'radiogroup',
						vertical: true,
						columns: 1,
						items: [
							{
								boxLabel: PSAFS.i18n.keys.customer.dlg.text.NEWCUSTOMERWITHCONTRACT,
								name: 'isContractCreation',
								inputValue: true,
								checked: true
							},
							{
								boxLabel: PSAFS.i18n.keys.customer.dlg.text.NEWCUSTOMERWITHOUTCONTRACT,
								name: 'isContractCreation',
								inputValue: false
							}
						]
					}
				]
			}
		}
	],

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
				permissionFieldName: PSAFS.modelGen.customer.CustomerBrowseViewOTOModel.metadata.customerExportListPermissionLevel.name
			},
			columns: function () {
				var metaData = PSAFS.modelGen.customer.CustomerItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER,
						tooltip: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER,
						metadata: metaData.businessCustomerNumber,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CUSTOMERNATIONALIDENT,
						tooltip: PSAFS.i18n.text.customer.field.label.CUSTOMERNATIONALIDENT,
						metadata: metaData.customerNationalIdent,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CUSTOMERBROKERIDENT,
						tooltip: PSAFS.i18n.text.customer.field.label.CUSTOMERBROKERIDENT,
						metadata: metaData.customerBrokerIdent,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.NAME,
						tooltip: PSAFS.i18n.text.common.field.label.NAME,
						metadata: metaData.customerName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.STREET,
						tooltip: PSAFS.i18n.text.common.field.label.STREET,
						metadata: metaData.street,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.STREETNUMBER,
						tooltip: PSAFS.i18n.text.common.field.label.STREETNUMBER,
						metadata: metaData.streetNumber,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.ZIP,
						tooltip: PSAFS.i18n.text.common.field.label.ZIP,
						metadata: metaData.zip,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.CITY,
						tooltip: PSAFS.i18n.text.common.field.label.CITY,
						metadata: metaData.city,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.dealer.grid.field.label.DEALERNUMBER,
						tooltip: PSAFS.i18n.text.dealer.grid.field.label.DEALERNUMBER,
						metadata: metaData.dealerNumber,
						renderer: 'linkRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.dealer.grid.column.title.DEALERNAME,
						tooltip: PSAFS.i18n.text.dealer.grid.column.title.DEALERNAME,
						metadata: metaData.dealerName,
						renderer: 'linkRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.grid.column.title.ISLOCALDEALER,
						tooltip: PSAFS.i18n.text.customer.grid.column.title.ISLOCALDEALER,
						metadata: metaData.isLocalDealer,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.SALESMAN,
						tooltip: PSAFS.i18n.text.customer.field.label.SALESMAN,
						metadata: metaData.responsibleDealerPersonName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
						tooltip: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
						metadata: metaData.responsibleSalesAreaKamUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.B2B_USER,
						tooltip: PSAFS.i18n.text.common.field.label.B2B_USER,
						metadata: metaData.responsibleSalesAreaB2bUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.KAMSALESAREA,
						tooltip: PSAFS.i18n.text.common.field.label.KAMSALESAREA,
						metadata: metaData.kamSalesAreaName,
						filter: {
							xtype: 'bcKeyValueCombo',
							addEmptyValue: true,
							bind: {
								store: '{kamSalesAreaStore}'
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.DEALERSALESAREA,
						tooltip: PSAFS.i18n.text.common.field.label.DEALERSALESAREA,
						metadata: metaData.salesAreaName,
						filter: {
							xtype: 'bcKeyValueCombo',
							addEmptyValue: true,
							bind: {
								store: '{dealerSalesAreaStore}'
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.DIRECTCUSTOMERCARE,
						tooltip: PSAFS.i18n.text.customer.field.label.DIRECTCUSTOMERCARE,
						metadata: metaData.isDirectCustomerCare,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.grid.field.label.CLASSIFICATION,
						tooltip: PSAFS.i18n.text.customer.grid.field.label.CLASSIFICATION,
						metadata: metaData.customerClassificationName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CUSTOMERTYPE,
						tooltip: PSAFS.i18n.text.customer.field.label.CUSTOMERTYPE,
						metadata: metaData.customerType,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.customer.CustomerType.systemName,
							addEmptyValue: true,
							listConfig: {
								minWidth: 120
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CUSTOMERRELATIONTYPE,
						tooltip: PSAFS.i18n.text.customer.field.label.CUSTOMERRELATIONTYPE,
						metadata: metaData.customerRelationType,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.customer.CustomerRelationType.systemName,
							addEmptyValue: true
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.grid.field.label.VEHICLE_ANNUAL_DEMAND,
						tooltip: PSAFS.i18n.text.customer.grid.field.label.VEHICLE_ANNUAL_DEMAND,
						metadata: metaData.vehicleAnnualDemand,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.keys.customer.grid.field.label.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT,
						tooltip: PSAFS.i18n.keys.customer.grid.field.label.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT,
						metadata: metaData.vehicleAnnualDemandForMandant,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.keys.customer.grid.field.label.VEHICLE_COUNT,
						tooltip: PSAFS.i18n.keys.customer.grid.field.label.VEHICLE_COUNT,
						metadata: metaData.vehicleCount,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.keys.customer.field.label.CONTRACTTYPE,
						tooltip: PSAFS.i18n.keys.customer.field.label.CONTRACTTYPE,
						metadata: metaData.contractTypeName,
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
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.grid.field.label.STATUS,
						tooltip: PSAFS.i18n.keys.customer.grid.tooltip.label.STATUS,
						metadata: metaData.contractState,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							bind: {
								store: '{statusStore}'
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CONTRACTVALIDUNTIL,
						tooltip: PSAFS.i18n.keys.customer.grid.tooltip.label.CONTRACTVALIDUNTIL,
						metadata: metaData.contractValidUntil,
						cellTooltip: true
					})
				]
			}  //columns end
		}  // browseGrid end
	],

	getNewCustomerWizardConfig: function () {
		return { xtype: 'psafsNewCustomerWizard' }
	}
});
