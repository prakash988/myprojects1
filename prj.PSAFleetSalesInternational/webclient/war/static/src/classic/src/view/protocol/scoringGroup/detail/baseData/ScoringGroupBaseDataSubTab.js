/**
 * Scoring Group SubTab View
 *
 * @author ilja.meleskevic
 * @since 17/08/2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.baseData.ScoringGroupBaseDataSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsScoringGroupBaseDataSubTab',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.NumberField',
		'BC.component.form.TextField',
		'BC.component.grid.GridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.form.field.Text',
		'Ext.grid.plugin.DragDrop',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupProtocolTypeItemOTOModel',
		'PSAFS.view.protocol.scoringGroup.detail.baseData.ScoringGroupBaseDataSubTabController',
		'PSAFS.view.protocol.scoringGroup.detail.baseData.ScoringGroupBaseDataSubTabViewModel'
	],

	viewModel: { type: 'psafsScoringGroupBaseDataSubTabViewModel' },
	controller: 'psafsScoringGroupBaseDataSubTabController',
	listeners: {
		render: 'onRender'
	},

	layout: {
		type: 'fit'
	},

	modeHolder: true,

	bind: {
		mode: '{scoringGroupTabMode}'
	},

	closable: false,

	title: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.TITLE,

	tbar: [
		PSAFS.component.Button.createButtonSave({
			handler: 'onScoringGroupBaseConditionSave',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
			bind: {
				behavior: '{saveScoringGroupBehavior}'
			},
			formBind: true
		}),
		PSAFS.component.Button.createButtonEdit({
			handler: 'onScoringGroupBaseConditionEditClick',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onScoringGroupBaseConditionCancelClick',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'scoringGroupBaseData',
			markEditableFields: true,
			scrollable: true,
			fieldDefaults: {
				labelWidth: 200
			},
			items: [
				{
					xtype: 'fieldset',
					title: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.fieldset.title.BASE_CONDITION,
					items: [
						{
							xtype: 'container',
							layout: {
								type: 'hbox',
								align: 'stretch'
							},

							margin: '0 10 10 0',
							items: [
								{
									xtype: 'container',
									width: 800,
									layout: {
										type: 'vbox',
										align: 'stretch'
									},

									margin: '0 10 10 0',

									items: [
										{
											xtype: 'container',
											layout: {
												type: 'hbox'
											},

											items: [
												{
													xtype: 'bcKeyValueCombo',
													reference: 'scoringGroupMarketCombo',
													fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.fieldlabel.MARKET,
													metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.market,
													permissionLevel: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.marketFieldPermissionLevel,
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
													defaultBindProperty: 'selection',
													queryCaching: false,
													forceSelection: true,
													bind: {
														store: '{scoringGroupBaseDataMarketStore}',
													},
													listeners: {
														select: 'onMarketSelect'
													},
													width: 400
												},
												{
													xtype: 'bcDisplayField',
													metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.marketCode,
													permissionLevel: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.marketFieldPermissionLevel,
													iconMapper: PSAFS.IconClassMap.marketCode,
													margin: '0 0 0 10',
													width: 30
												}
											]
										},

										{
											xtype: 'container',
											layout: {
												type: 'hbox'
											},

											items: [

												{
													xtype: 'bcKeyValueCombo',
													reference: 'scoringGroupMandantCombo',
													fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.fieldlabel.BRAND,
													metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.mandant,
													defaultBindProperty: 'selection',
													queryCaching: false,
													forceSelection: true,
													permissionLevel: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.mandantFieldPermissionLevel,
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
													bind: {
														store: '{scoringGroupBaseDataMandantStore}',
														behavior: '{mandantBehavior}'
													},
													listeners: {
														select: 'onMandantSelect'
													},
													width: 400
												},
												{
													xtype: 'bcDisplayField',
													metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.mandantCode,
													permissionLevel: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.mandantFieldPermissionLevel,
													iconMapper: PSAFS.IconClassMap.mandantCode,
													margin: '0 0 0 10',
													width: 30
												}
											]
										},
										{
											xtype: 'bcDisplayField',
											fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.fieldlabel.SCORING_GROUP_ID,
											metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.scoringGroupCode,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										},
										{
											xtype: 'bcTextField',
											fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.fieldlabel.SCORING_GROUP_NAME,
											metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.scoringGroupName,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										},
										{
											xtype: 'bcDateField',
											reference: 'validSinceField',
											fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.fieldlabel.VALID_FROM,
											metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.validSince,
											permissionLevel: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.validSinceFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											// createPermissionRestrictedModeBehavior: true,
											bindOn: 'both',
											bind: {
												minValue: '{scoringGroupBaseData.minimalValidSince}',
												maxValue: '{scoringGroupBaseData.validUntil}',
											},
											listeners: {
												change: 'onValidPeriodChange'
											}
										},
										{
											xtype: 'bcDateField',
											reference: 'validUntilField',
											fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.fieldlabel.VALID_UNTIL,
											metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.validUntil,
											permissionLevel: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.validUntilFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											// createPermissionRestrictedModeBehavior: true,
											bindOn: 'both',
											bind: {
												minValue: '{scoringGroupBaseData.validSince}',
												maxValue: '{scoringGroupBaseData.maximalValidUntil}'
											},
											listeners: {
												change: 'onValidPeriodChange'
											}
										},
										{
											xtype: 'fieldcontainer',
											layout: {
												type: 'hbox',
												align: 'stretch'
											},
											margin: '5 0 5 0',
											hidden: false,

											items: [
												{
													xtype: 'bcKeyValueCombo',
													reference: 'scoringGroupModelSetCombo',
													fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.fieldlabel.MODEL_SET,
													metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.carModelSet,
													permissionLevel: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.carModelSetFieldPermissionLevel,
													defaultBindProperty: 'selection',
													queryCaching: false,
													forceSelection: true,
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
													width: 400,
													bind: {
														store: '{scoringGroupModelSetStore}',
														behavior: '{modelSetBehavior}'
													},
													listeners: {
														select: 'onModelSetSelect'
													},
													flex: 1
												},
												PSAFS.component.Button.createButtonClose({
													text: undefined,
													tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.field.modelSet.REMOVE_TOOLTIP,
													modeBehavior: undefined,
													handler: 'onModelSetDelete',
													formLine: true,
													hidden: true,
													margin: '0 0 0 10',
													width: 30,
													bind: {
														behavior: '{removeModelSetBtnBehavior}'
													}
												})
											]
										},
										{
											xtype: 'bcNumberField',
											fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.fieldlabel.SOLICITATION_ORDER,
											metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.solicitationOrder,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										},
										{
											xtype: 'bcDisplayField',
											fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.fieldlabel.STATUS,
											metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.scoringGroupState,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										},
										{
											xtype: 'fieldset',
											title: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.fieldset.title.GROUPED_PROTOCOL_TYPES,
											height: 400,
											// width: 500,
											margin: '0 0 0 0',

											items: [
												{
													xtype: 'bcDisplayField',
													value: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.scoringMatrixWarning.MSG,
													width: 450,
													margin: '10 10 10 10',
													fieldStyle: 'color: red;',
													bind: {
														hidden: '{isScoringMatrixWarningHidden}',
													},
												},
												{
													xtype: 'bcGridPanel',
													reference: 'scoringGroupProtocolTypeGrid',
													scrollable: true,
													flex: 1,
													margin: '10 10 10 10',
													border: true,
													bodyBorder: true,

													bind: {
														store: '{protocolTypeListStore}',
														selection: '{selectedRecord}'
													},

													viewConfig: {
														plugins: [{
															ptype: 'gridviewdragdrop',
															id: 'gridviewdragdrop-protocol-type-list',
														}],
														copy: false,

													},
													plugins: [{
														ptype: 'bcCellEditingPlugin',
														clicksToEdit: 1,
														listeners: {
															beforeedit: 'onBeforeCellEdit',
															edit: 'onCellEdit'
														}
													}
													],
													listeners: {
														drop: 'onDrop'
													},
													tbar: [
														PSAFS.component.Button.createButtonNew({
															text: undefined,
															modeBehavior: undefined,
															handler: 'onOpenProtocolTypeDialog',
															hidden: true,
															bind: {
																behavior: '{addProtocolTypeBehavior}'
															}
														}),
														PSAFS.component.Button.createButtonDelete({
															text: undefined,
															modeBehavior: undefined,
															handler: 'onProtocolTypeRemove',
															hidden: true,
															bind: {
																behavior: '{removeProtocolTypeBehavior}'
															}
														})
													],
													sortableColumns: false,
													columns: function () {
														const getCol = BC.utils.ClassicGridUtils.getColumnByType,
															metaData = PSAFS.modelGen.protocol.scoring.ScoringGroupProtocolTypeItemOTOModel.metadata;

														return [
															getCol({
																text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.protocolTypeGrid.column.grid_level.TEXT,
																metadata: metaData.scoringLevel,
																flex: 1,
																align: 'center',
																cellTooltip: true,
															}),
															getCol({
																text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.protocolTypeGrid.column.prot_type_ID.TEXT,
																metadata: metaData.protocolTypeCode,
																flex: 2,
																cellTooltip: true
															}),
															getCol({
																text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.protocolTypeGrid.column.protocol_type.TEXT,
																metadata: metaData.protocolTypeName,
																flex: 2,
																cellTooltip: true
															}),
															getCol({
																text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.protocolTypeGrid.column.promo_code.TEXT,
																metadata: metaData.promoCodes,
																flex: 1,
																align: 'center',
																cellTooltip: true
															}),
															getCol({
																text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.protocolTypeGrid.column.scoring_matrix.TEXT,
																metadata: metaData.pointsFrom,
																flex: 1,
																align: 'center',
																cellTooltip: true,
																editor: {
																	xtype: 'bcNumberField',
																	submitLocaleSeparator: true,
																	format: BC.utils.NumberUtils.formats.DECIMAL,
																	minValue: 0,
																	fieldStyle: 'text-align:center;'
																},
																renderer: 'scoringMatrixRenderer'
															})

														];
													}
												}
											]
										},
									]
								}, // end of left container
								{
									xtype: 'fieldset',
									title: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.fieldset.title.SOLICITATION_PARAMETERS,
									width: 600,
									margin: '0 0 10 0',
									items: [
										{
											xtype: 'container',
											layout: {
												type: 'vbox',
												align: 'stretch'
											},
											items: [
												{
													xtype: 'bcCheckBox',
													defaultBindProperty: null,
													boxLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.field.automaticScoringAllowed.LABEL,
													eventTypeId: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.automaticScoringAllowed.name,
													//modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
													labelWidth: 200,
													bind: {
														value: '{scoringGroupBaseData.automaticScoringAllowed}',
														behavior: '{automaticScoringCheckboxBehavior}'
													},
													border: false,
													listeners: {
														change: 'onAutomaticScoringAllowedChange'
														// change: function (checkbox, value) {
														// 	checkbox.lookupController().setAutomaticProtocolApprovalValue(value);
														// }
													},
												},
												{
													xtype: 'bcCheckBox',
													defaultBindProperty: null,
													boxLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.field.AUTOMATICPROTOCOLAPPROVALFORDEFAULTLEVELALLOWED,
													eventTypeId: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.automaticProtocolApprovalForDefaultLevelAllowed.name,
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
													labelWidth: 200,
													margin: '0, 0, 0, 10',
													bind: {
														value: '{scoringGroupBaseData.automaticProtocolApprovalForDefaultLevelAllowed}',
														behavior: '{automaticProtocolApprovalCheckboxBehavior}'
													},
													border: false,

												},
												{
													xtype: 'container',
													layout: {
														type: 'hbox',
														align: 'stretch'
													},
													items: [
														{
															xtype: 'bcNumberField',
															fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.baseData.ScoringGroupBaseDataSubTab.fieldLabel.MINFORCEDMANUALSOLICITATIONSCORINGPOINTTHRESHOLD,
															bind: {
																permissionLevel: '{scoringPointThresholdPermission}'
															},
															margin: '10, 0, 0, 15',
															anchor: '100%',
															labelWidth: 350,
															fieldStyle: 'font-weight: bold; text-align: center;',
															style: {
																width: '420px;',
																height: '25px;',
															},
															metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.minForcedManualSolicitationScoringPointThreshold,
															modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
														},
														{
															xtype: 'bcDisplayField',
															value: PSAFS.i18n.text.view.protocol.scoringGroup.detail.baseData.ScoringGroupBaseDataSubTab.displayField.SCORINGPOINTS,
															margin: '6, 0, 0, 10',
														}
													]
												},

												{
													xtype: 'container',
													reference: 'scoringGroupSubTabPromocodeContainer',
													layout: {
														type: 'hbox',
														align: 'stretch'
													},
												},
												{
													xtype: 'bcLocalizedEnumCombo',
													reference: 'scoringGroupProtocolValidityCombo',
													fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.fieldlabel.DEFAULT_PROTOCOL_VALIDITY,
													labelWidth: 200,
													metadata: PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.defaultProtocolValidityType,
													enumName: PSAFS.EnumMetadata.protocol.ProtocolValidityType.systemName,
													forceSelection: true,
													defaultBindProperty: 'selection',
													queryCaching: false,
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
													listeners: {
														change: 'onProtocolValidityChanged'
													},
												}

											]
										}
									]
								}, // end of right container
							]
						}, //end of main container
					]
				}
			]
		}
	]
});