/**
 * Protocol Grid
 *
 * @author Vivek.gn
 * @since 24-09-2020
 */
Ext.define('PSAFS.component.grid.protocol.ProtocolGrid', {
	extend: 'BC.component.grid.BrowseGridPanel',
	alias: 'widget.psafsProtocolGrid',

	requires: [
		'BC.EnumMetadata',
		'BC.component.Button',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.FilterLocalizedEnumCombo',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ResourceUtils',
		'Ext.button.Button',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.component.grid.plugin.GridToolboxPlugin',
		'PSAFS.component.grid.protocol.ProtocolGridController',
		'PSAFS.component.grid.protocol.ProtocolGridViewModel',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.ProtocolItemOTOModel'
	],

	uses: [
		'PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel',
		'PSAFS.view.protocol.detail.ProtocolDetailTab'
	],

	viewModel: { type: 'psafsProtocolGridViewModel' },
	controller: /*  */ 'psafsProtocolGridController',

	pagingConfig: {
		buttons: [
			PSAFS.component.Button.createButtonNew({
				text: PSAFS.i18n.text.CREATE_PROTOCOL,
				handler: 'onNewProtocol',
				hidden: true,
				bind: {
					permissionLevel: '{protocolCreationPermissionLevel}',
					tooltip: '{createProtocolBtnTooltip}',
					style: '{createProtocolBtnStyle}',
				},
				height: 30
			}),
			PSAFS.component.Button.createButtonNewMultiple({
				text: EXT.i18n.Localizator.createKey(PSAFS, '$$component.grid.protocol.ProtocolGrid.button.multiBrand||Create Multi Brand Protocols##'),
				handler: 'onNewForCustomerCreationDialog',
				hidden: true,
				bind: {
					permissionLevel: '{customerProtocolMassCreationPermissionLevel}',
					tooltip: '{protocolMassCreationBtnTooltip}',
					style: '{protocolMassCreationBtnStyle}',
				},
				height: 30
			}),
			BC.component.Button.createButtonDetail({
				handler: 'onBtnDetail',
				highlight: true,
				disabled: true,
				bind: {
					disabled: '{!selectedRecord}'
				}
			}),
			PSAFS.component.Button.createButtonNew({
				text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.button.text.CREATE_SOLICITATION,
				tooltip: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.button.tooltip.CREATE_SOLICITATION,
				handler: 'onNewSolicitation',
				hidden: true,
				bind: {
					permissionLevel: '{protocolSolicitationCreationPermissionLevel}'
				},
				height: 30
			}),
		],
		prependButtons: true,
		bind: {
			loadParams: '{pagingLoadParams}'
		}
	},

	getProtocolDetailTabConfig: function () {
		return { xtype: 'psafsProtocolDetailTab' };
	},

	gridConfig: 'later',
	bind: {
		store: '{gridStore}',
		selection: '{selectedRecord}',
		gridConfig: '{gridConfig}'
	},
	exportConfig: {
		permissionFieldName: PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel.metadata.protocolListExportPermissionLevel.name
	},
	flex: 1,

	listeners: {
		itemdblclick: 'onBtnDetail'
	},
	viewConfig: {
		/**
		 *  A row is rendered with light-gray color when there is protocol warning
		 * @param {PSAFS.modelGen.protocol.ProtocolItemOTOModel} record
		 * @param {Number} index
		 * @returns {null|string}
		 */
		getRowClass: function (record, index) {
			return (record.get(PSAFS.modelGen.protocol.ProtocolItemOTOModel.metadata.protocolValidityWarning.name))
				? 'protocol-grid-validity-warning'
				: null;
		}
	},

	plugins: [
		{
			ptype: 'psafsGridToolboxPlugin',
			tools: [
				'-',  //toolbox-separator
				{
					xtype: 'button',
					iconCls: 'fa fa-cog',
					bind: {
						hidden: '{contextMenuCogHidden}'
					},
					hidden: true,
					menu: {
						ui: 'navigation-toolbar-menu',
						defaults: {
							ui: 'main-submenu-button',
							textAlign: 'left'
						},
						plain: true,
						items: [
							{
								xtype: 'button',
								text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.cogMenu.protocolCarModelOverlappingReportGeneration.TEXT,
								permissionName: PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel.metadata.protocolCarModelOverlappingReportGenerationPermissionLevel.name,
								handler: function () {
									const grid = this.up('psafsProtocolGrid'),
										params = grid.getGridRequestParams() || {};

									BC.utils.ResourceUtils.generateAndDownloadFile({
										requestConfig: {
											url: 'protocol/getProtocolCarModelOverlappingReportAsyncProcess.json',
											params: BC.utils.RequestUtils.encodeRequestParams(params)
										}
									}, true);
								}
							},
						]
					}
				}
			]
		}
	],

	columns: function () {
		const m = PSAFS.modelGen.protocol.ProtocolItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;

		return [

			getCol({
				text: PSAFS.i18n.text.MARKET,
				tooltip: PSAFS.i18n.text.MARKET,
				metadata: m.marketName,
				filter: {
					xtype: 'bcKeyValueCombo',
					operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
					store: {
						type: 'bcKeyValueStore',
						url: 'protocol/readAvailableFilterMarketNameList.json',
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
					storeLoadUrl: 'protocol/readAvailableFilterMandantList.json'
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.common.column.text.ORIGIN_TYPE,
				tooltip: PSAFS.i18n.text.common.column.tooltip.ORIGIN_TYPE,
				metadata: m.originType,
				iconMapper: PSAFS.IconClassMap,
				iconOnly: true,
				align: 'center',
				filter: {
					xtype: 'bcLocalizedEnumCombo',
					iconMapper: PSAFS.IconClassMap,
					matchFieldWidth: false,
					addEmptyValue: true
				}
			}),
			getCol({
				text: PSAFS.i18n.text.customer.field.label.FLEET_SALES_ID,
				tooltip: PSAFS.i18n.text.customer.field.label.FLEET_SALES_ID,
				metadata: m.customerCode,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.customer.field.label.CUSTOMER_NATIONAL_IDENT,
				tooltip: PSAFS.i18n.text.customer.field.tooltip.CUSTOMER_CODE1,
				metadata: m.customerNationalIdent,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.customerRrdiNumber.LABEL,
				tooltip: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.customerRrdiNumber.TOOLTIP,
				metadata: m.customerRrdiNumber,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.customer.field.label.CUSTOMER_LEGAL_NAME,
				tooltip: PSAFS.i18n.text.customer.field.tooltip.CUSTOMER_LEGAL_NAME,
				metadata: m.customerLegalName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.PROTOCOL_ID,
				tooltip: PSAFS.i18n.text.PROTOCOL_ID,
				metadata: m.protocolCode,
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
					autoLoadOnValue: true,
					bind: {
						store: '{protocolTypeNamesStore}'
					}
				},
				cellTooltip: true
			}),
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
				text: PSAFS.i18n.text.PROTOCOL_BEHAVIOR,
				tooltip: PSAFS.i18n.text.PROTOCOL_BEHAVIOR,
				metadata: m.protocolBehavior,
				filter: {
					xtype: 'bcFilterLocalizedEnumCombo',
					enumName: PSAFS.EnumMetadata.protocol.ProtocolBehavior.systemName,
					addEmptyValue: true
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.protocol.grid.column.label.PROTOCOL_LEVEL,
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
				text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.tcoCode.LABEL,
				tooltip: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.tcoCode.TOOLTIP,
				metadata: m.tcoCode,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.tcoUsageType.LABEL,
				tooltip: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.tcoUsageType.TOOLTIP,
				metadata: m.tcoUsageType,
				filter: {
					xtype: 'bcFilterLocalizedEnumCombo',
					addEmptyValue: true,
					listConfig: {
						minWidth: 100
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.cashCcbCode.LABEL,
				tooltip: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.cashCcbCode.TOOLTIP,
				metadata: m.cashCcbCode,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.leaserCcbCode.LABEL,
				tooltip: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.leaserCcbCode.TOOLTIP,
				metadata: m.leaserCcbCode,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.PARENT_ACCOUNT,
				tooltip: PSAFS.i18n.text.PARENT_ACCOUNT,
				metadata: m.parentCustomerName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.TARGET_VOLUME,
				tooltip: PSAFS.i18n.text.TARGET_VOLUME,
				metadata: m.targetCarCount,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.ACTUAL_VOLUME,
				tooltip: PSAFS.i18n.text.ACTUAL_VOLUME,
				metadata: m.currentCarCount,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.PROTOCOL_FINANCING_TYPE,
				tooltip: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.PROTOCOL_FINANCING_TYPE_TOOLTIP,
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
				text: PSAFS.i18n.text.COMMENT,
				metadata: m.comment,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.DEALERACCESSTYPE,
				tooltip: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.DEALERACCESSTYPE_TOOLTIP,
				metadata: m.protocolDealerAccessType,
				filter: {
					xtype: 'bcFilterLocalizedEnumCombo',
					enumName: PSAFS.EnumMetadata.protocol.ProtocolDealerAccessType.systemName,
					addEmptyValue: true,
					listConfig: {
						minWidth: 120
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.PROTOCOLDEALERS,
				tooltip: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.PROTOCOLDEALERS_TOOLTIP,
				metadata: m.protocolDealers,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.PROTOCOLLEASERS,
				tooltip: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.PROTOCOLLEASERS_TOOLTIP,
				metadata: m.protocolLeasers,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.OWNER,
				tooltip: PSAFS.i18n.text.OWNER,
				metadata: m.ownerUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.OWNERAREANAME,
				tooltip: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.OWNERAREANAME_TOOLTIP,
				metadata: m.ownerAreaName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.OWNERAREATYPE,
				tooltip: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.OWNERAREATYPE_TOOLTIP,
				metadata: m.ownerAreaType,
				filter: {
					xtype: 'bcKeyValueCombo',
					operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
					store: {
						type: 'bcKeyValueStore',
						url: 'protocol/readAvailableFilterOwnerAreaTypeList.json',
						addEmptyValue: true
					}
				},
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.VALID_FROM,
				tooltip: PSAFS.i18n.text.VALID_FROM,
				metadata: m.validSince,
				renderer: 'validSinceRenderer'
			}),
			getCol({
				text: PSAFS.i18n.text.VALID_TILL,
				tooltip: PSAFS.i18n.text.VALID_TILL,
				metadata: m.validUntil,
				renderer: 'validUntilRenderer'
			}),
			getCol({
				text: PSAFS.i18n.text.grid.protocol.ProtocolGrid.text.CURRENTPROFITABILITYSTUDYSTATE,
				tooltip: PSAFS.i18n.text.grid.protocol.ProtocolGrid.tooltip.CURRENTPROFITABILITYSTUDYSTATE,
				metadata: m.currentProfitabilityStudyState,
				cellTooltip: true,
				renderer: function (val, meta, record) {
					const state = record.get('currentProfitabilityStudyState') ? record.get('currentProfitabilityStudyState').id : null;

					if (PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.VALIDATED.name === state) {
						meta.tdCls = 'contribStatusValidatedCls';
					} else if (PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.IN_PROCESS.name === state) {
						meta.tdCls = 'contribStatusInProcessCls';
					} else if (PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.NOT_STARTED.name === state) {
						meta.tdCls = 'contribStatusNotStartedCls';
					} else if (PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.ERROR.name === state) {
						meta.tdCls = 'contribStatusErrorCls';
					}

					return val.text;
				}
			}),
			PSAFS.component.grid.ColumnFactory.confidentialColumn(m.confidential),
			getCol({
				text: PSAFS.i18n.text.STATUS,
				tooltip: PSAFS.i18n.text.STATUS,
				metadata: m.protocolState,
				matchFieldWidth: false,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.STATUS_FROM,
				tooltip: PSAFS.i18n.text.STATUS_FROM,
				metadata: m.protocolStateChangedAt
			}),
			getCol({
				text: PSAFS.i18n.text.STATUS_BY,
				tooltip: PSAFS.i18n.text.STATUS_BY,
				metadata: m.protocolStateChangedByUserName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.OPEN,
				tooltip: PSAFS.i18n.text.OPEN,
				metadata: m.openProtocolState,
				filter: {
					xtype: 'bcBooleanCombo',
					iconMapper: PSAFS.IconClassMap,
					addEmptyValue: true
				},
				iconMapper: PSAFS.IconClassMap,
				iconOnly: true
			}),
			getCol({
				text: PSAFS.i18n.text.RESPONSIBILITY,
				tooltip: PSAFS.i18n.text.RESPONSIBILITY,
				metadata: m.responsibleUserGroup,
				cellTooltip: true
			}),
			PSAFS.component.grid.ColumnFactory.changedDateColumn(m.changedAt),
			PSAFS.component.grid.ColumnFactory.changedByUserColumn(m.changedByUserName),
			PSAFS.component.grid.ColumnFactory.createdDateColumn(m.createdAt),
			PSAFS.component.grid.ColumnFactory.createdByUserColumn(m.createdByUserName),
			{
				text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.PAYMENTTERM,
				height: 80,
				style: { 'text-align': 'center' },
				columns: [
					getCol({
						text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.LEADTIMETYPENAME,
						tooltip: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.LEADTIMETYPENAME_TOOLTIP,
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
						text: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.LEADTIMEINDAYS,
						tooltip: PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.LEADTIMEINDAYS_TOOLTIP,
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