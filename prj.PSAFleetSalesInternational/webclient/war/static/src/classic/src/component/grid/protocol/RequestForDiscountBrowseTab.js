/**
 * Request For Discount Browse Tab
 *
 * @author priyanka.khatawate
 * @since 12-01-2021
 */
Ext.define('PSAFS.component.grid.protocol.RequestForDiscountBrowseTab', {
	extend: 'BC.component.grid.BrowseGridPanel',
	alias: 'widget.psafsRequestForDiscountBrowseTab',


	requires: [
		'BC.EnumMetadata',
		'BC.component.Button',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterLocalizedEnumCombo',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'BC.utils.DateUtils',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.component.grid.protocol.RequestForDiscountBrowseTabController',
		'PSAFS.component.grid.protocol.RequestForDiscountBrowseTabViewModel',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.request.ProtocolRequestBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel'
	],

	uses: [
		'PSAFS.modelGen.protocol.request.ProtocolRequestBrowseViewOTOModel'
	],

	viewModel: { type: 'psafsRequestForDiscountBrowseTabViewModel' },
	controller: /*  */ 'psafsRequestForDiscountBrowseTabController',

	gridConfig: 'later',

	bind: {
		store: '{gridStore}',
		selection: '{selectedRecord}',
		gridConfig: '{gridConfig}'
	},
	pagingConfig: {
		buttons: [
			BC.component.Button.createButtonDetail({
				handler: 'onBtnDetail',
				highlight: true,
				disabled: true,
				bind: {
					disabled: '{!selectedRecord}'
				}
			})
		],
		prependButtons: true
	},
	listeners: {
		itemdblclick: 'onBtnDetail',
		render: 'onGridRender'
	},
	exportConfig: {
		permissionFieldName: PSAFS.modelGen.protocol.request.ProtocolRequestBrowseViewOTOModel.metadata.protocolRequestListExportPermissionLevel.name
	},
	flex: 1,

	columns: function () {
		const m = PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;

		return [
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.PROTOCOLREQUESTCODE,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.PROTOCOLREQUESTCODE1,
				metadata: m.protocolRequestCode,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.MARKET,
				tooltip: PSAFS.i18n.text.MARKET,
				metadata: m.marketName,
				filter: {
					xtype: 'bcKeyValueCombo',
					operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
					store: {
						type: 'bcKeyValueStore',
						url: 'protocolRequest/readAvailableFilterMarketNameList.json',
						addEmptyValue: true
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.BRAND,
				tooltip: PSAFS.i18n.text.BRAND,
				metadata: m.mandant,
				filter: {
					xtype: 'bcMandantColumnFilter',
					storeLoadUrl: 'protocolRequest/readAvailableFilterMandantList.json'
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.PROTOCOLREQUESTTYPE1,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.PROTOCOLREQUESTTYPE,
				metadata: m.protocolRequestType,
				filter: {
					xtype: 'bcFilterLocalizedEnumCombo',
					enumName: PSAFS.EnumMetadata.protocol.ProtocolRequestType.systemName,
					addEmptyValue: true,
					listConfig: {
						minWidth: 120
					}
				},
				cellTooltip: true
			}),
			PSAFS.component.grid.ColumnFactory.protocolCodeColumn(m.protocolCode, m.protocolId),
			getCol({
				text: PSAFS.i18n.text.SALES_TYPE1,
				tooltip: PSAFS.i18n.text.SALES_TYPE1,
				metadata: m.protocolSalesType,
				filter: {
					xtype: 'bcFilterLocalizedEnumCombo',
					enumName: PSAFS.EnumMetadata.protocol.ProtocolSalesType.systemName,
					addEmptyValue: true,
					listConfig: {
						minWidth: 120
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.PROTOCOL_TYPE1,
				tooltip: PSAFS.i18n.text.PROTOCOL_TYPE1,
				metadata: m.protocolTypeName,
				filter: {
					xtype: 'bcKeyValueCombo',
					editable: true,
					hideTrigger: true,
					width: '100%',
					minChars: 3,
					queryParam: 'query',
					forceSelection: true,
					disabled: false,
					matchFieldWidth: false,
					bind: {
						store: '{protocolTypeNamesStore}'
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.PROTOCOLE_LEVEL,
				tooltip: PSAFS.i18n.text.PROTOCOLE_LEVEL,
				metadata: m.protocolLevel,
				filter: {
					xtype: 'bcFilterLocalizedEnumCombo',
					enumName: PSAFS.EnumMetadata.protocol.ProtocolLevel.systemName,
					addEmptyValue: true,
					listConfig: {
						minWidth: 120
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.PROMO_CODE,
				tooltip: PSAFS.i18n.text.PROMO_CODE,
				metadata: m.promoCodes,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.PROMO_NAME,
				tooltip: PSAFS.i18n.text.PROMO_NAME,
				metadata: m.promoCodeNames,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.CUSTOMERCODE1,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.CUSTOMERCODE,
				metadata: m.customerCode,
				renderer: 'customerCodeLinkRenderer',
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.customer.field.label.CUSTOMER_NATIONAL_IDENT,
				tooltip: PSAFS.i18n.text.customer.field.tooltip.CUSTOMER_CODE1,
				metadata: m.customerNationalIdent,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.CUSTOMERLEGALNAME1,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.CUSTOMERLEGALNAME,
				metadata: m.customerLegalName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.dealer.grid.field.label.DEALERNUMBER,
				tooltip: PSAFS.i18n.text.dealer.grid.field.label.DEALERNUMBER,
				metadata: m.dealerNumber,
				renderer: 'dealerNumberLinkRenderer',
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.dealer.grid.column.title.DEALERNAME,
				tooltip: PSAFS.i18n.text.dealer.grid.column.title.DEALERNAME,
				metadata: m.dealerName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.OWNER,
				tooltip: PSAFS.i18n.text.OWNER,
				metadata: m.ownerUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.OWNERAREA_LABEL,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.OWNERAREA_TOOLTIP,
				metadata: m.ownerAreaName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.OWNERAREATYPE,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.OWNERAREATYPE_TOOLTIP,
				metadata: m.ownerAreaType,
				filter: {
					xtype: 'bcKeyValueCombo',
					operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
					store: {
						type: 'bcKeyValueStore',
						url: 'protocolRequest/readAvailableFilterOwnerAreaTypeList.json',
						addEmptyValue: true
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.PROTOCOLFINANCINGTYPE,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.PROTOCOLFINANCINGTYPE_TOOLTIP,
				metadata: m.protocolFinancingType,
				filter: {
					xtype: 'bcFilterLocalizedEnumCombo',
					enumName: PSAFS.EnumMetadata.protocol.ProtocolFinancingType.systemName,
					addEmptyValue: true,
					listConfig: {
						minWidth: 120
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.CARMODELNAME,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.CARMODELNAME1,
				metadata: m.carModelCount,
				align: 'center',
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.TOTALANNUALDEMAND1,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.TOTALANNUALDEMAND,
				metadata: m.totalAnnualDemand,
				align: 'center',
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.COMMENT,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.COMMENT1,
				metadata: m.comment,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.grid.protocol.RequestForDiscountBrowseTab.text.CURRENTPROFITABILITYSTUDYSTATE,
				tooltip: PSAFS.i18n.text.grid.protocol.RequestForDiscountBrowseTab.tooltip.CURRENTPROFITABILITYSTUDYSTATE,
				metadata: m.currentProfitabilityStudyState,
				cellTooltip: true,
				renderer: function (val, meta, record) {
					const state = record.get('currentProfitabilityStudyState') ? record.get('currentProfitabilityStudyState').id : null;

					if (PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.VALIDATED.name === state) {
						meta.tdCls = 'contribStatusValidatedCls'
					} else if (PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.IN_PROCESS.name === state) {
						meta.tdCls = 'contribStatusInProcessCls'
					} else if (PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.NOT_STARTED.name === state) {
						meta.tdCls = 'contribStatusNotStartedCls'
					} else if (PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.ERROR.name === state) {
						meta.tdCls = 'contribStatusErrorCls'
					}

					return val.text;
				}
			}),
			PSAFS.component.grid.ColumnFactory.confidentialColumn(m.confidential),
			getCol({
				text: PSAFS.i18n.text.STATUS,
				tooltip: PSAFS.i18n.text.STATUS,
				metadata: m.protocolRequestState,
				matchFieldWidth: false,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.PROCESSED,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.PROCESSED1,
				metadata: m.processed,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				iconOnly: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.CREATEDAT,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.CREATEDAT1,
				metadata: m.createdAt,
				format: BC.utils.DateUtils.formats.DATE_ONLY,
				align: 'center',
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.CREATEDAT_TIME,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.CREATEDAT_TIME1,
				metadata: m.createdAt,
				format: BC.utils.DateUtils.formats.TIME_WITHOUT_SECONDS,
				align: 'center',
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.CREATEDBYUSERNAME1,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.CREATEDBYUSERNAME,
				metadata: m.createdByUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.RESPONSIBLEUSERNAME_HISTORIC,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.RESPONSIBLEUSERNAME_HISTORIC1,
				metadata: m.responsibleUserName,
				hidden: true,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.request.browse.grid.column.RESPONSIBLEUSERGROUP,
				tooltip: PSAFS.i18n.text.request.browse.grid.column.RESPONSIBLEUSERGROUP1,
				metadata: m.responsibleUserGroup,
				cellTooltip: true
			}),
			{
				text: PSAFS.i18n.text.request.browse.grid.column.PAYMENTTERM,
				height: 80,
				style: { 'text-align': 'center' },
				columns: [
					getCol({
						text: PSAFS.i18n.text.request.browse.grid.column.LEADTIMETYPENAME,
						tooltip: PSAFS.i18n.text.request.browse.grid.column.LEADTIMETYPENAME_TOOLTIP,
						metadata: m.paymentTermLeadTypeName,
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
						text: PSAFS.i18n.text.request.browse.grid.column.LEADTIMEINDAYS,
						tooltip: PSAFS.i18n.text.request.browse.grid.column.LEADTIMEINDAYS_TOOLTIP,
						metadata: m.paymentTermLeadTimeInDays,
						renderer: 'onLeadTimeInDaysRenderer',
						style: { 'text-align': 'center' },
						align: 'center',
						cellTooltip: true
					})
				]
			},
		]
	}
});