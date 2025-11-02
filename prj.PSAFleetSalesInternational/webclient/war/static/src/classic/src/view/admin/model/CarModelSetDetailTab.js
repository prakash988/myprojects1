/**
 * CarModelSetDetailTab
 *
 * @author Sreeraj Rajappan
 * @since 14-06-2018
 */
Ext.define('PSAFS.view.admin.model.CarModelSetDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCarModelSetDetailTab',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterTextField',
		'BC.component.grid.plugin.GridHeaderFilterPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.grid.plugin.DragDrop',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.admin.model.FilterCarModelAttributeField',
		'PSAFS.component.form.FormDisplayField',
		'PSAFS.component.plugin.OriginTypeLogoPlugin',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CarModelSetDetailOTOModel',
		'PSAFS.modelGen.admin.CarModelSetMemberItemOTOModel',
		'PSAFS.view.admin.model.CarModelSetDetailTabController',
		'PSAFS.view.admin.model.CarModelSetDetailTabViewModel',
		'PSAFS.view.admin.model.plugin.CarModelSetGridHeaderFilterPlugin'
	],

	uses: [
		'PSAFS.view.admin.model.CarModelDetailTab2'
	],

	viewModel: { type: 'psafsCarModelSetDetailTabViewModel' },
	controller: 'psafsCarModelSetDetailTabController',

	modeHolder: true,
	bind: {
		title: '{tabTitle}',
		mode: '{tabMode}',
		ddEnabled: '{isPositionChangeMode}'
	},

	setDdEnabled: function (enabled) {
		this.down('bcBrowseGridPanel').getView().findPlugin('gridviewdragdrop')[enabled ? 'enable' : 'disable']();
	},

	listeners: {
		render: 'onRender'
	},

	layout: 'fit',

	getCarModelDetailTabConfig: function () {
		return { xtype: 'psafsCarModelDetailTab2' };
	},

	getCarModelSetDetailTabConfig: function () {
		return { xtype: 'psafsCarModelSetDetailTab' };
	},

	lazyItems: [
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'carModelNameDialog',
			width: 500,
			height: 150,
			title: PSAFS.i18n.text.admin.model.dlg.title.CAR_MODEL_NAME,

			closable: false,
			constrain: true,
			modal: true,
			modeHolder: true,
			autoForceMode: true,
			validateOnShow: true,

			form: {
				xtype: 'bcFormPanel',
				margin: 0,
				padding: 0,
				markEditableFields: true,
				trackResetOnLoad: true,
				bbar: [
					'->',
					PSAFS.component.Button.createButtonSave({
						handler: 'onCarModelNameDialogSave',
						formBind: true,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					}),
					PSAFS.component.Button.createButtonClose({
						handler: 'onCarModelNameDialogClose',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					})
				],

				layout: {
					type: 'vbox',
					align: 'stretch'
				},

				defaults: {
					margin: '5 0 0 0',
					labelWidth: 140
				},
				items: [
					{
						xtype: 'bcKeyValueCombo',
						fieldLabel: PSAFS.i18n.text.admin.model.dlg.title.CAR_MODEL_NAME,//
						emptyText: PSAFS.i18n.text.admin.model.dlg.title.SELECT_CAR_MODEL,
						editable: true,
						hideTrigger: true,
						width: 450,
						minChars: 3,
						allowBlank: false,
						enableKeyEvents: true,
						labelStyle: 'padding-top: 2px !important;',
						queryParam: 'query',
						bind: {
							store: '{carModelStore}',
							selection: '{selectedCarModel}'
						}
					}
				]
			}
		}
	],

	bbar: [
		'->',
		PSAFS.component.Button.createButtonEdit({
			handler: 'onDisplayToDealerClick',
			iconCls: null,
			hidden: true,
			text: PSAFS.i18n.text.DISPLAY_TO_DEALER,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				permissionLevel: '{carModelSetDetailData.carModelSetPublishingPermissionLevel}'
			}
		}),
		PSAFS.component.Button.createButtonDelete({
			handler: 'onDelete',
			reference: 'psafsDeleteBtn',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				modeBehavior: '{carModelSetDeletionBtnMB}'
			}
		}),
		PSAFS.component.Button.createButtonCopy({
			handler: 'onCopyCarModelSet',
			text: PSAFS.i18n.text.admin.model.detail.btn.text.COPY,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				modeBehavior: '{carModelSetCopyBtnMB}'
			}
		}),
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			reference: 'psafsEditBtn',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				modeBehavior: '{carModelSetModificationBtnMB}'
			}
		}),
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onCancel',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			cls: 'header-container-psa',
			bindToRecord: 'carModelSetDetailData',
			markEditableFields: true,
			padding: '0',
			bodyPadding: 0,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			scrollable: true,
			defaults: {
				minWidth: 1360
			},
			items: [
				{
					xtype: 'psafsHeaderContainer',
					layout: {
						type: 'hbox',
						align: 'stretch'

					},
					defaults: {
						xtype: 'container',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},

						defaults: {
							width: 350,
							labelWidth: 200,
							labelStyle: 'line-height: 14px;'
						}

					},
					plugins: [
						{
							ptype: 'psafsOriginTypeLogoPlugin',
							bindToRecordName: 'carModelSetDetailData'
						}
					],
					items: [
						{
							flex: 1,
							items: [
								{
									xtype: 'container',
									height: 28,
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									minWidth: 450,
									defaults: {
										labelWidth: 160,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
									},
									items: [
										{
											xtype: 'psafsFormDisplayField',
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_SET_CODE,
											metadata: PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.carModelSetCode,
											labelCls: 'x-form-item-label x-form-item-label-default hide-required-field-marker',
											labelWidth: 200,
											minWidth: 275
										},
										{
											xtype: 'box',
											flex: 1,
											style: 'visibility: hidden;'
										},
										{
											xtype: 'bcKeyValueCombo',
											width: 180,
											labelWidth: 70,
											maxHeight: 18,
											triggerAction: 'all',
											forceSelection: true,
											fieldLabel: PSAFS.i18n.text.MARKET,
											metadata: PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.market,
											bind: {
												store: '{marketStore}',
												modeBehavior: '{marketFieldModeBehavior}'
											},
											listeners: {
												select: 'onMarketSelect'
											}
										},
										{
											xtype: 'bcKeyValueCombo',
											width: 180,
											labelWidth: 70,
											maxHeight: 18,
											triggerAction: 'all',
											forceSelection: true,
											margin: '0 18 0 18',
											fieldLabel: PSAFS.i18n.text.BRAND,
											metadata: PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.mandant,
											bind: {
												store: '{mandantStore}',
												selection: '{mandantSelection}',
												modeBehavior: '{mandantFieldModeBehavior}'
											},
											listeners: {
												select: 'onMandantSelect'
											}
										},
										{
											xtype: 'bcPrimitiveValueCombobox',
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.YEAR,
											width: 160,
											labelWidth: 50,
											maxHeight: 18,
											triggerAction: 'all',
											forceSelection: true,
											editable: true,
											metadata: PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.year,
											bind: {
												store: '{yearComboStore}',
												selection: '{selectedYear}',
												modeBehavior: '{yearFieldModeBehavior}'
											},
											listeners: {
												select: 'onYearSelect'
											}
										}
									]
								},
								{
									xtype: 'bcTextField',
									height: 22,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_SET_NAME,
									metadata: PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.carModelSetName,
									bind: {
										modeBehavior: '{carModelSetNameFieldModeBehavior}'
									}
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									defaults: {
										labelStyle: 'line-height: 18px;',
										//height: 18
									},
									margin: '5 0 5 200',
									items: [
										{
											xtype: 'bcCheckBox',
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											boxLabel: PSAFS.i18n.text.admin.model.field.label.IS_ACTIVE,
											metadata: PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.active,
											bind: {
												modeBehavior: '{activeFieldModeBehavior}'
											}
										},
										{
											xtype: 'bcCheckBox',
											margin: '0 0 0 50',
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
											boxLabel: PSAFS.i18n.text.admin.model.field.label.IS_USED,
											metadata: PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.used
										},
										{
											xtype: 'bcCheckBox',
											margin: '0 0 0 50',
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
											boxLabel: PSAFS.i18n.text.DISPLAY_TO_DEALER,
											metadata: PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.availableForDealers
										}
									]
								}
							]
						},
						{
							xtype: 'container',
							layout: {
								type: 'vbox',
								align: 'right'
							},
							defaults: {
								xtype: 'bcDisplayField',
								width: 360,
								labelWidth: 160,
								labelCls: 'hide-required-field-marker',
								height: 18
							},
							minWidth: 400,
							items: [
								{

									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CREATED_BY,
									metadata: PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.createdByUserName
								},
								{
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CREATED_AT,
									metadata: PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.createdAt
								},
								{
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CHANGED_BY,
									metadata: PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.changedByUserName
								},
								{
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CHANGED_AT,
									metadata: PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.changedAt
								}
							]
						}
					]
				},
				{
					xtype: 'box',
					height: 1,
					width: '100%',
					style: 'background: #ccc;'
				},
				{
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'bcBrowseGridPanel',
							reference: 'carModelSetGrid',
							flex: 2,
							height: 650,
							minWidth: 1180,
							// pagingConfig: false,
							filteringConfig: { ptype: 'bcCarModelSetGridHeaderFilterPlugin' },
							bind: {
								store: '{gridStore}',
								selection: '{selectedRecord}',
								sortable: '{!isPositionChangeMode}'
							},
							viewConfig: {
								forceFit: false,
								plugins: [{
									ptype: 'gridviewdragdrop',
									pluginId: 'gridviewdragdrop-car-model-list'
								}],
								copy: false
							},
							gridConfig: null,
							rowNumbererConfig: null,
							exportConfig: null,
							tbar: [
								PSAFS.component.Button.createButtonNew({
									handler: 'onAddNewRow',
									text: PSAFS.i18n.text.admin.model.btn.text.ADD_MODEL,
									disabled: true,
									bind: {
										//disabled: '{!selectedYear}',
										modeBehavior: '{gridBtnAddBehavior}'
										// modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
									}
								}),
								PSAFS.component.Button.createButtonDelete({
									handler: 'onRemoveRow',
									text: PSAFS.i18n.text.admin.model.btn.text.REMOVE_MODEL,
									disabled: true,
									bind: {
										disabled: '{!selectedRecord}',
										// modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
										modeBehavior: '{gridBtnRemoveBehavior}'
									}
								}),
								PSAFS.component.Button.createButtonEdit({
									handler: 'onChangePosition',
									text: PSAFS.i18n.text.admin.model.title.CHANGE_POSITION,
									bind: {
										modeBehavior: '{gridBtnCreateAndEditBehavior}'
									}
								})
							],
							listeners: {
								beforedrop: 'onBeforeDrop',
								itemdblclick: 'onBtnDetail'
							},
							columns: function () {
								var metaData = PSAFS.modelGen.admin.CarModelSetMemberItemOTOModel.metadata,
									getCol = function (col, skipDefault) {
										if (!skipDefault) {
											col = BC.utils.ClassicGridUtils.getColumnByType(col);
										}
										col.filter = Ext.apply({}, col.filter);
										col.filter.bind = Ext.apply({ hidden: '{isPositionChangeMode}' }, col.filter.bind);
										return col;
									};

								return [
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.SORT_ORDER,
										tooltip: PSAFS.i18n.text.admin.model.field.label.SORT_ORDER,
										metadata: metaData.sortOrder,
										width: 60,
										cellTooltip: true
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_CODE,
										tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_CODE,
										metadata: metaData.carModelCode,
										width: 160,
										cellTooltip: true
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_NAME,
										tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_NAME,
										metadata: metaData.carModelName,
										flex: 1,
										cellTooltip: true
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.CAR_LINE_CODE,
										tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_LINE_CODE,
										metadata: metaData.carLineCode,
										width: 100,
										cellTooltip: true
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.COMMERCIAL_CAR_MODEL_CONDITION,
										tooltip: PSAFS.i18n.text.admin.model.field.label.tooltip.COMMERCIAL_CAR_MODEL_CONDITION,
										metadata: metaData.commercialCarModelCondition,
										renderer: 'carModelAttributeCellValueRenderer',
										width: 100,
										cellTooltip: true,
										filter: {
											xtype: 'psafsFilterCarModelAttributeField'
										}
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.COMMERCIAL_CAR_MODEL_VERSION_CONDITION,
										tooltip: PSAFS.i18n.text.admin.model.field.label.tooltip.COMMERCIAL_CAR_MODEL_VERSION_CONDITION,
										metadata: metaData.commercialCarModelVersionCondition,
										renderer: 'carModelAttributeCellValueRenderer',
										width: 100,
										cellTooltip: true,
										filter: {
											xtype: 'psafsFilterCarModelAttributeField'
										}
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.LOGISTIC_CAR_MODEL_VERSION_CONDITION,
										tooltip: PSAFS.i18n.text.admin.model.field.tooltip.LOGISTIC_CAR_MODEL_VERSION_CONDITION,
										metadata: metaData.logisticCarModelVersionCondition,
										renderer: 'carModelAttributeCellValueRenderer',
										width: 100,
										cellTooltip: true,
										filter: {
											xtype: 'psafsFilterCarModelAttributeField'
										}
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.CAR_SERIE_CONDITION,
										tooltip: PSAFS.i18n.text.admin.model.field.label.tooltip.CAR_SERIE_CONDITION,
										metadata: metaData.carSerieCondition,
										renderer: 'carModelAttributeCellValueRenderer',
										width: 100,
										cellTooltip: true,
										filter: {
											xtype: 'psafsFilterCarModelAttributeField'
										}
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.CAR_SPECIAL_SERIE_CONDITION,
										tooltip: PSAFS.i18n.text.admin.model.field.label.tooltip.CAR_SPECIAL_SERIE_CONDITION,
										metadata: metaData.carSpecialSerieCondition,
										renderer: 'carModelAttributeCellValueRenderer',
										width: 100,
										cellTooltip: true,
										filter: {
											xtype: 'psafsFilterCarModelAttributeField'
										}
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.CAR_BODY_CONDITION,
										tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_BODY_CONDITION,
										metadata: metaData.carBodyCondition,
										renderer: 'carModelAttributeCellValueRenderer',
										width: 100,
										cellTooltip: true,
										filter: {
											xtype: 'psafsFilterCarModelAttributeField'
										}
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.CAR_DESIGN_CONDITION,
										tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_DESIGN_CONDITION,
										metadata: metaData.carDesignCondition,
										renderer: 'carModelAttributeCellValueRenderer',
										width: 100,
										cellTooltip: true,
										filter: {
											xtype: 'psafsFilterCarModelAttributeField'
										}
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.CAR_ENGINE_CONDITION,
										tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_ENGINE_CONDITION,
										metadata: metaData.carEngineCondition,
										renderer: 'carModelAttributeCellValueRenderer',
										width: 100,
										cellTooltip: true,
										filter: {
											xtype: 'psafsFilterCarModelAttributeField'
										}
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.CAR_GEAR_BOX,
										tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_GEAR_BOX,
										metadata: metaData.carGearBoxCondition,
										renderer: 'carModelAttributeCellValueRenderer',
										width: 100,
										cellTooltip: true,
										filter: {
											xtype: 'psafsFilterCarModelAttributeField'
										}
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.COUNTRY_CONDITION,
										tooltip: PSAFS.i18n.text.admin.model.field.label.COUNTRY_CONDITION,
										metadata: metaData.countryCondition,
										renderer: 'carModelAttributeCellValueRenderer',
										width: 100,
										cellTooltip: true,
										filter: {
											xtype: 'psafsFilterCarModelAttributeField'
										}
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.CUSTOMER_SEGMENT_CONDITION,
										tooltip: PSAFS.i18n.text.admin.model.field.label.CUSTOMER_SEGMENT_CONDITION,
										metadata: metaData.customerSegmentCondition,
										renderer: 'carModelAttributeCellValueRenderer',
										width: 100,
										cellTooltip: true,
										filter: {
											xtype: 'psafsFilterCarModelAttributeField'
										}
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_YEAR,
										tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_YEAR,
										metadata: metaData.carModelYearCondition,
										renderer: 'carModelAttributeCellValueRenderer',
										width: 100,
										cellTooltip: true,
										filter: {
											xtype: 'psafsFilterCarModelAttributeField'
										}
									}),
									getCol({
										text: PSAFS.i18n.text.admin.model.field.label.CAR_FUEL_TYPE,
										tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_FUEL_TYPE,
										metadata: metaData.carFuelTypeCondition,
										renderer: 'carModelAttributeCellValueRenderer',
										width: 100,
										cellTooltip: true,
										filter: {
											xtype: 'psafsFilterCarModelAttributeField'
										}
									})
								]
							}  //columns end
						},
						{
							xtype: 'container',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							flex: 1,
							minWidth: 320,
							margin: '17 20 0 15',
							items: [
								{
									xtype: 'bcTextArea',
									width: '98%',
									height: 300,
									labelAlign: 'top',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.DESCRIPTION,
									metadata: PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata.description,
									bind: {
										modeBehavior: '{descriptionFieldModeBehavior}'
									}
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									items: [
										{
											xtype: 'box',
											listeners: {
												render: 'onValidateLinkRender'
											},
											hidden: true,
											bind: {
												html: '{validateLink}',
												hidden: '{isViewMode}'
											}
										},
										{
											xtype: 'button',
											padding: 0,
											reference: 'validateResultBtn',
											border: false,
											hidden: true,
											style: {
												background: 'transparent'
											},
											bind: {
												hidden: '{isValidateResultHidden}'
											},
											margin: '0 0 0 5'
										}
									]
								}
							]
						}
					]
				}
			]
		}
	]
});