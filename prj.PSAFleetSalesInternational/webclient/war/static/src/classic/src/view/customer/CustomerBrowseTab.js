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
		'BC.EnumMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerBrowseViewOTOModel',
		'PSAFS.modelGen.customer.CustomerItemOTOModel',
		'PSAFS.view.customer.CustomerBrowseTabController',
		'PSAFS.view.customer.CustomerBrowseTabViewModel',
		'PSAFS.view.customer.CustomerDetailTab'
	],

	uses: [
		'BC.utils.ClassicGridUtils'
	],

	viewModel: { type: 'psafsCustomerBrowseTabViewModel' },
	controller: /*  */ 'psafsCustomerBrowseTabController',

	getCustomerDetailTabConfig: function () {
		return { xtype: 'psafsCustomerDetailTab' };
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
			pagingConfig: {
				bind: {
					loadParams: '{pagingLoadParams}'
				}
			},
			columns: function () {
				const metaData = PSAFS.modelGen.customer.CustomerItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.MARKET,
						tooltip: PSAFS.i18n.text.MARKET,
						metadata: metaData.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							bind: {
								store: '{marketNameStore}'
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.FLEET_SALES_ID,
						tooltip: PSAFS.i18n.text.customer.field.label.FLEET_SALES_ID,
						metadata: metaData.customerCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CUSTOMER_NATIONAL_IDENT,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.CUSTOMER_CODE1,
						metadata: metaData.customerNationalIdent,
						cellTooltip: true
					}),
					getCol({
						/* HPTASK temp localization */
						text: PSAFS.i18n.text.view.customer.CustomerDetailTab.field.CUSTOMERVATIDENT,
						tooltip: PSAFS.i18n.text.view.customer.CustomerDetailTab.field.CUSTOMERVATIDENT,
						metadata: metaData.customerVatIdent,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CUSTOMER_LEGAL_NAME,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.CUSTOMER_LEGAL_NAME,
						metadata: metaData.customerLegalName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.DUNS_NUMBER,
						tooltip: PSAFS.i18n.text.customer.field.label.DUNS_NUMBER,
						metadata: metaData.dunsNumber,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.customerRrdiNumbers.LABEL,
						tooltip: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.customerRrdiNumbers.TOOLTIP,
						metadata: metaData.customerRrdiNumbers,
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
						text: PSAFS.i18n.text.CLIENT_MANAGEMENT_TYPE___SHORTCUT_CMT,
						tooltip: PSAFS.i18n.text.CLIENT_MANAGEMENT_TYPE,
						metadata: metaData.customerCareType,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							addEmptyValue: true,
							listConfig: {
								minWidth: 120
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
						tooltip: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
						metadata: metaData.responsibleKamUserName,
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.RESPONSIBLEZONEMANAGERUSERNAME,
						tooltip: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.RESPONSIBLEZONEMANAGERUSERNAME_TOOLTIP,
						metadata: metaData.responsibleZoneManagerUserName,
						cellTooltip: true,
						sortable: false
					}),
					getCol({
						text: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.KAMDISTRICTNAME,
						tooltip: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.KAMDISTRICTNAME_TOOLTIP,
						metadata: metaData.kamDistrictName,
						filter: {
							xtype: 'bcKeyValueCombo',
							bind: {
								store: '{kamDistrictStore}'
							}
						},
						cellTooltip: true,
					}),
					getCol({
						text: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.SALESAREANAME,
						tooltip: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.SALESAREANAME_TOOLTIP,
						metadata: metaData.salesAreaName,
						filter: {
							xtype: 'bcKeyValueCombo',
							bind: {
								store: '{salesAreaStore}'
							}
						},
						cellTooltip: true,
						sortable: false
					}),
					{
						text: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.PAYMENTTERM,
						height: 80,
						style: { 'text-align': 'center' },
						columns: [
							getCol({
								text: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.LEADTIMETYPENAME,
								tooltip: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.LEADTIMETYPENAME_TOOLTIP,
								metadata: metaData.paymentTermLeadTypeName,
								align: 'center',
								cellTooltip: true,
								filter: {
									xtype: 'bcKeyValueCombo',
									operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
									dataType: 'BCcDataId',
									forceSelection: true,
									bind: {
										store: '{paymentTermLeadTimeTypeNameStore}'
									}
								},
							}),
							getCol({
								text: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.LEADTIMEINDAYS,
								tooltip: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.LEADTIMEINDAYS_TOOLTIP,
								metadata: metaData.paymentTermLeadTimeInDays,
								renderer: 'onLeadTimeInDaysRenderer',
								style: { 'text-align': 'center' },
								align: 'center',
								cellTooltip: true
							})
						]
					},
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
						text: PSAFS.i18n.text.customer.field.label.PRIORITY,
						tooltip: PSAFS.i18n.text.customer.field.label.PRIORITY,
						metadata: metaData.customerClassificationName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.LEASER,
						tooltip: PSAFS.i18n.text.LEASER,
						metadata: metaData.isLeaser,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CLIENT_TYPE,
						tooltip: PSAFS.i18n.text.customer.field.label.CLIENT_TYPE,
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
						text: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.CUSTOMERHIERARCHY,
						tooltip: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.CUSTOMERHIERARCHY_TOOLTIP,
						metadata: metaData.customerRelationType,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.customer.CustomerRelationType.systemName,
							addEmptyValue: true
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.MASTERCUSTOMERNAME,
						tooltip: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.MASTERCUSTOMERNAME_TOOLTIP,
						metadata: metaData.masterCustomerLegalName,
						cellTooltip: true,
						renderer: 'parentCustomerRenderer'
					}),
					getCol({
						text: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.masterCustomerRrdiNumbers.LABEL,
						tooltip: PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.masterCustomerRrdiNumbers.TOOLTIP,
						metadata: metaData.masterCustomerRrdiNumbers,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customerBrowseTab.column.CUSTOMERBUSINESSTYPENAME_LABEL,
						tooltip: PSAFS.i18n.text.customerBrowseTab.column.CUSTOMERBUSINESSTYPENAME_TOOLTIP,
						metadata: metaData.customerBusinessTypeName,
						cellTooltip: true,
						filter: {
							xtype: 'bcKeyValueCombo',
							bind: {
								store: '{customerBusinessTypeStore}'
							}
						}
					}),
					getCol({
						text: PSAFS.i18n.text.PEUGEOTPROTOCOLREMAININGDAYS_SHORT_RV_P,
						tooltip: PSAFS.i18n.text.REMAINING_VALIDITY_PEUGEOT,
						metadata: metaData.peugeotProtocolRemainingDays,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.CITROENPROTOCOLREMAININGDAYS_SHORT_RV_C,
						tooltip: PSAFS.i18n.text.REMAINING_VALIDITY_CITROEN,
						metadata: metaData.citroenProtocolRemainingDays,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.DSPROTOCOLREMAININGDAYS_SHORT_RV_D,
						tooltip: PSAFS.i18n.text.REMAINING_VALIDITY_DS,
						metadata: metaData.dsProtocolRemainingDays,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.OPELPROTOCOLREMAININGDAYS_SHORT_RV_OV,
						tooltip: PSAFS.i18n.text.REMAINING_VALIDITY_OV,
						metadata: metaData.opelProtocolRemainingDays,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.grid.field.label.VEHICLE_ANNUAL_DEMAND,
						tooltip: PSAFS.i18n.text.customer.grid.field.label.VEHICLE_ANNUAL_DEMAND,
						metadata: metaData.totalAnnualDemand,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.profile.field.label.PEUGEOTANNUALDEMAND,
						tooltip: PSAFS.i18n.text.customer.profile.field.label.PEUGEOTANNUALDEMAND,
						metadata: metaData.peugeotAnnualDemand,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.profile.field.label.CITROENANNUALDEMAND,
						tooltip: PSAFS.i18n.text.customer.profile.field.label.CITROENANNUALDEMAND,
						metadata: metaData.citroenAnnualDemand,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.profile.field.label.DSANNUALDEMAND,
						tooltip: PSAFS.i18n.text.customer.profile.field.label.DSANNUALDEMAND,
						metadata: metaData.dsAnnualDemand,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.profile.field.label.OPELANNUALDEMAND,
						tooltip: PSAFS.i18n.text.customer.profile.field.label.OPELANNUALDEMAND,
						metadata: metaData.opelAnnualDemand,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.keys.customer.grid.field.label.VEHICLE_COUNT,
						tooltip: PSAFS.i18n.keys.customer.grid.field.label.VEHICLE_COUNT,
						metadata: metaData.carCount,
						cellTooltip: true
					}),
					PSAFS.component.grid.ColumnFactory.changedDateColumn(metaData.changedAt),
					PSAFS.component.grid.ColumnFactory.changedByUserColumn(metaData.changedByUserName),
					PSAFS.component.grid.ColumnFactory.createdDateColumn(metaData.createdAt),
					PSAFS.component.grid.ColumnFactory.createdByUserColumn(metaData.createdByUserName),
				]
			}  //columns end
		}  // browseGrid end
	],
});