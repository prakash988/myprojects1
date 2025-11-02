/**
 * Authorization browse tab
 *
 * @author bretislav.kindl
 * @since 12.10.2021
 */
Ext.define('PSAFS.view.protocol.authorization.AuthorizationBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsAuthorizationBrowseTab',

	requires: [
		'BC.ToMetadata',
		'BC.component.form.CheckBox',
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.RadioGroup',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.feature.RecordSummaryFeature',
		'BC.utils.ClassicGridUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.grid.feature.RecordSummaryFeature',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelItemOTOModel',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationDataOTOModel',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel',
		'PSAFS.view.protocol.authorization.AuthorizationBrowseTabController',
		'PSAFS.view.protocol.authorization.AuthorizationBrowseTabViewModel'
	],

	uses: [
		'PSAFS.view.protocol.authorization.AuthorizationInconsistencyBrowseTab'
	],

	controller: /*  */ 'psafsAuthorizationBrowseTabController',
	viewModel: { type: 'psafsAuthorizationBrowseTabModel' },

	listeners: {
		render: 'onRefresh'
	},

	getAuthorizationInconsistencyBrowseTab: function () {
		return { xtype: 'psafsAuthorizationInconsistencyBrowseTab' };
	},

	title: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.TITLE,
	bind: {
		title: '{title}'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	scrollable: true,

	items: [
		{
			xtype: 'psafsHeaderContainer',
			bindToRecord: 'protocolAuthorizationData',
			scrollable: true,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			height: 240,
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					scrollable: 'x',
					defaults: {
						xtype: 'fieldset',
						margin: '0 15 0 0',
						minHeight: 200,
						defaults: {
							labelWidth: 150
						}
					},
					items: [
						{
							title: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.fieldset.title.ATTRIBUTES,
							width: 800,
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							items: [
								{
									xtype: 'psafsHeaderContainer',
									bindToRecord: 'protocolAuthorizationData.protocolAuthorizationFilter',
									reference: 'filterFormContainer',
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									defaults: {
										xtype: 'container',
										flex: 1,
										layout: {
											type: 'vbox'
										},
										defaults: {
											labelWidth: 150
										}
									},
									items: [
										{
											items: [
												{
													xtype: 'bcKeyValueCombo',
													fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.combobox.label.MARKET,
													metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.market,
													editable: false,
													forceSelection: true,
													queryCaching: false,
													defaultBindProperty: 'selection',
													permissionLevel: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.marketFieldPermissionLevel,
													listeners: {
														change: 'onMarketChange'
													},
													bind: {
														store: '{marketStore}',
													}
												},
												{
													xtype: 'bcKeyValueCombo',
													fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.combobox.label.MANDANT,
													metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.mandant,
													editable: false,
													forceSelection: true,
													queryCaching: false,
													permissionLevel: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.mandantFieldPermissionLevel,
													listeners: {
														change: 'onMandantChange'
													},
													defaultBindProperty: 'selection',
													bind: {
														store: '{mandantStore}',
													}
												},
												{
													xtype: 'bcKeyValueCombo',
													fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.combobox.label.PROTOCOLAUTHORIZATIONLEVEL,
													metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.protocolAuthorizationLevel,
													forceSelection: true,
													bind: {
														store: '{protocolAuthorizationLevelStore}'
													},
													listeners: {
														change: 'activateRecalculateButton'
													}
												},
												{
													xtype: 'bcLocalizedEnumCombo',
													enumName: PSAFS.EnumMetadata.protocol.ProtocolBehavior.systemName,
													fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.combobox.label.PROTOCOLBEHAVIOR,
													metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.protocolBehavior,
													forceSelection: true,
													listeners: {
														change: 'activateRecalculateButton'
													}
												},
												{
													xtype: 'bcKeyValueCombo',
													metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.discountType,
													editable: false,
													forceSelection: true,
													queryCaching: false,
													reference: 'discountTypeCombo',
													bind: {
														disabled: '{discountTypeDisabled}',
														fieldLabel: '{discountTypeLabel}',
														store: '{discountTypeStore}'
													},
													listeners: {
														change: 'activateRecalculateButton'
													}
												},
												{
													xtype: 'bcLocalizedEnumCombo',
													enumName: PSAFS.EnumMetadata.protocol.authorization.ProtocolAuthorizationProtocolLevel.systemName,
													fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.combobox.label.PROTOCOLLEVEL,
													metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.protocolLevel,
													forceSelection: true,
													listeners: {
														change: 'onProtocolLevelChange'
													}
												}
											]
										},
										{
											padding: '0 0 0 25',
											items: [
												{
													xtype: 'bcCheckBox',
													boxLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.checkbox.label.ONLYACTIVEPROMOCODES,
													metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.onlyActivePromoCodes,
													listeners: {
														change: 'activateRecalculateButton'
													}
												},
												{
													xtype: 'bcCheckBox',
													boxLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.checkbox.UNUSEDPROMOCODESINCLUDED,
													metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.unusedPromoCodesIncluded,
													listeners: {
														change: 'activateRecalculateButton'
													},
													hidden: true,
													bind: {
														hidden: '{unusedPromoCodesIncludedDisabled}'
													}
												},
												{
													xtype: 'fieldcontainer',
													bind: {
														permissionLevel: "{protocolAuthorizationData.protocolAuthorizationFilter.protocolBaseConditionReferenceDateFieldPermissionLevel}"
													},
													items: [
														{
															xtype: 'bcCheckBox',
															boxLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.header.PROTOCOLBASECONDITIONFILTERACTIVE,
															metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.protocolBaseConditionFilterActive,
															listeners: {
																change: 'activateRecalculateButton'
															}
														},
														{
															xtype: 'bcDateField',
															metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.protocolBaseConditionReferenceDate,
															allowBlank: false,
															width: 150,
															labelWidth: 0,
															padding: '0 0 0 25',
															hidden: true,
															listeners: {
																select: 'activateRecalculateButton',
																change: 'onProtocolBaseConditionReferenceDateChange'
															},
															bind: {
																hidden: '{!protocolAuthorizationData.protocolAuthorizationFilter.protocolBaseConditionFilterActive}'
															}
														}
													]
												},
												{
													xtype: 'bcRadioGroup',
													metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.exportType,
													dataPropertyName: BC.ToMetadata.localizedEnumOTO.fields.id.name,
													columns: 1,
													flex: 1, //width issue fix for IE
													vertical: true,
													anchor: '100%',
													items: [
														{
															boxLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.header.exportType.FILTERED,
															inputValue: PSAFS.EnumMetadata.protocol.authorization.ProtocolAuthorizationExportType.constants.FILTERED.name,
															defaultBindProperty: null,
															listeners: {
																change: 'activateRecalculateButton'
															}
														},
														{
															boxLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.header.exportType.ALL,
															inputValue: PSAFS.EnumMetadata.protocol.authorization.ProtocolAuthorizationExportType.constants.ALL.name,
															defaultBindProperty: null,
															listeners: {
																change: 'activateRecalculateButton'
															}
														}
													]
												},
											]
										}
									]
								}
							]
						},
						{
							title: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.fieldset.title.STATISTICS,
							width: 320,
							defaults: {
								labelWidth: 150,
								margin: '0 0 5 0',
							},
							items: [
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.field.CONFLICTCOUNT,
									metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationDataOTOModel.metadata.conflictCount,
									fieldStyle: 'min-width: 70px; padding-left:5px;',
									renderer: 'conflictErrorRenderer'
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.field.EMPTYDISCOUNTCOUNT,
									metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationDataOTOModel.metadata.emptyDiscountCount,
									fieldStyle: 'min-width: 70px; padding-left:5px;',
									renderer: 'emptyDiscountRenderer'
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.field.IMPORTERRORCOUNT,
									metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationDataOTOModel.metadata.importErrorCount,
									fieldStyle: 'min-width: 70px; padding-left:5px;',
									renderer: 'conflictErrorRenderer'
								},
								{
									xtype: 'container',
									layout: {
										type: 'vbox',
										// align: 'stretch'
									},
									margin: '20 0 0 0',
									reference: 'documentButtonsContainer',
									items: [
										{
											xtype: 'container',
											layout: {
												type: 'hbox',
												// align: 'stretch'
											},
											items: [
												{
													xtype: 'button',
													text: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.button.EXPORT,
													margin: '0 15 0 0',
													bind: {
														permissionLevel: '{protocolAuthorizationData.protocolAuthorizationExportPermissionLevel}'
													},
													handler: 'onExportButton'
												},
												{
													xtype: 'button',
													text: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.button.IMPORT,
													bind: {
														permissionLevel: '{protocolAuthorizationData.protocolAuthorizationImportPermissionLevel}'
													},
													handler: 'onImportButton'
												}
											]
										},
										{
											xtype: 'button',
											margin: '10 0 0 0',
											text: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.button.INCONSISTENCY,
											bind: {
												permissionLevel: '{protocolAuthorizationData.protocolAuthorizationInconsistencyListViewingPermissionLevel}'
											},
											handler: 'onInconsistencyButton'
										}
									]
								}
							]

						},
						{
							title: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.fieldset.title.CHANGES,
							width: 320,
							items: [
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.field.CREATEDAT,
									metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationDataOTOModel.metadata.createdAt
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.field.CREATEDBYUSERNAME,
									metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationDataOTOModel.metadata.createdByUserName
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.field.CHANGEDAT,
									metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationDataOTOModel.metadata.changedAt
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.field.CHANGEDBYUSERNAME,
									metadata: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationDataOTOModel.metadata.changedByUserName
								},
								{
									xtype: 'button',
									text: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.button.RECALCULATE,
									margin: '15 0 0 0',
									reference: 'recalculateButton',
									hidden: true,
									handler: 'onFilter'
								}
							]
						}
					]
				}
			]
		},
		{
			xtype: 'box',
			hidden: true,
			bind: {
				hidden: '{!gridHidden}'
			},
			margin: '0 0 0 15',
			html: '<h4>' + PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.RECALCULATION_REQUIRED + '</h4>'
		},
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}',
				hidden: '{gridHidden}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelBrowseViewOTOModel.metadata.protocolAuthorizationCarModelListExportPermissionLevel.name
			},
			hidden: true,
			reference: 'authorizationGridPanel',
			listeners: {
				beforegridreconfigure: 'beforeProtocolAuthorizationGridReconfigure',
				cellclick: 'onGridCellClick'
			},
			features: [{
				//TODO Remove this class permanently when project's dependency lib.Sencha.bc.common will have been updated up 7.2.5+ version
				ftype: 'psafsRecordSummaryFeature',
				//ftype: 'bcRecordSummaryFeature',
				dock: 'top',
				listeners: {
					summaryclick: function (sender, column, record) {
						const value = record.get(column.dataIndex);
						if (value && value.modificationPermissionLevel === 'ENABLED') {
							sender.grid.lookupController().openAuthorizationRestrictionDialog(value.protocolAuthorizationRestrictionId, true);
						}
					}
				},
				getSummary: function (store, type, field) {

					if (!this.showSummaryRow) {
						return;
					}

					if (this.view.lookupViewModel().get('protocolAuthorizationType') !== PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.MARGIN.name) {
						this.toggleSummaryRow(false);
					}

					if (type === 'record') {
						if (store.getSummaryRecord() && !Ext.isEmpty(store.getSummaryRecord().get(field))) {

						} else if (store.getSummaryRecord()
							&& !Ext.isEmpty(store.getSummaryRecord().get(PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelItemOTOModel.metadata.restrictionValueMap.name))
							&& store.getSummaryRecord().get(PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelItemOTOModel.metadata.restrictionValueMap.name)[field]) {
							return store.getSummaryRecord().get(PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelItemOTOModel.metadata.restrictionValueMap.name)[field];
						} else {
							return '';
						}
					} else {
						if (type) {
							throw 'Invalid summaryType: "' + type + '"  - ' + this.getClassName() + ' allows only the "record" summaryType.'
						}
					}
				}
			}],
			flex: 1,
			enableLocking: true,
			enableColumnMove: false,
			border: true,
			columnLines: true,
			rowLines: true,
			defaultListenerScope: true,
			columns: function () {
				const m = PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [{
					text: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.column.group.PROMOCODES,
					height: 80,
					minWidth: 470,
					style: {
						'text-align': 'center'
					},
					locked: true,
					columns: [
						getCol({
							text: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.column.CARMODELCODE,
							tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.column.CARMODELCODE_TOOLTIP,
							metadata: m.carModelCode,
							flex: 2,
							cellTooltip: true,
							locked: true,
							renderer: function (value, metaData, record) {
								return this.lookupController().onProtocolAuthorizationRenderer(value, metaData, record);
							}
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.column.CARMODELNAME,
							tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.column.CARMODELNAME_TOOLTIP,
							metadata: m.carModelName,
							flex: 2,
							cellTooltip: true,
							locked: true,
							renderer: function (value, metaData, record) {
								return this.lookupController().onProtocolAuthorizationRenderer(value, metaData, record);
							}
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.column.CARLINECODE,
							tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.column.CARLINECODE_TOOLTIP,
							metadata: m.carLineCode,
							flex: 2,
							cellTooltip: true,
							locked: true,
							renderer: function (value, metaData, record) {
								return this.lookupController().onProtocolAuthorizationRenderer(value, metaData, record);
							}
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.column.CARLINENAME,
							tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.column.CARLINENAME_TOOLTIP,
							metadata: m.carLineName,
							flex: 2,
							cellTooltip: true,
							locked: true,
							renderer: function (value, metaData, record) {
								return this.lookupController().onProtocolAuthorizationRenderer(value, metaData, record);
							},
							summaryRenderer: function () {
								return PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.column.carLineName.SUMMARY_TEXT;
							}
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.column.CARUTILIZATION,
							tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.column.CARUTILIZATION_TOOLTIP,
							metadata: m.carUtilization,
							flex: 1,
							cellTooltip: true,
							locked: true,
							renderer: function (value, metaData, record) {
								return this.lookupController().onProtocolAuthorizationRenderer(value, metaData, record);
							}
						})
					]
				}
				]
			}
		}
	]
});