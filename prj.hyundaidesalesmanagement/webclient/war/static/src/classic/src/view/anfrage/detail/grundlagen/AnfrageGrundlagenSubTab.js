/**
 * Anfrage detail - Grundlagen subtab view
 *
 * @author roman.klimes
 * @since 02.08.2016
 */
Ext.define('HDSM.view.anfrage.detail.grundlagen.AnfrageGrundlagenSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.hdsmAnfrageGrundlagenSubTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.GridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'HDSM.i18n',
		'HDSM.view.anfrage.detail.grundlagen.AnfrageGrundlagenSubTabController',
		'HDSM.view.anfrage.detail.grundlagen.AnfrageGrundlagenSubTabViewModel'
	],

	uses: [
		'BC.component.Button',
		'BC.component.grid.column.BooleanIconColumn',
		'BC.component.grid.column.RowNumbererColumn',
		'BC.utils.DateUtils',
		'Ext.toolbar.Fill',
		'HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel',
		'HDSM.modelGen.anfrage.AnfrageCommentItemOTOModel',
		//'HDSM.modelGen.common.CommonCommentItemOTOModel',
		'HDSM.modelGen.common.CommonLongAndStringOTOModel',
		'HDSM.view.common.BemerkungEditDialog'
	],

	viewModel: {
		type: 'hdsmAnfrageGrundlagenSubTabViewModel'
	},
	controller: 'hdsmAnfrageGrundlagenSubTabController',

	modeHolder: true,

	bind: {
		mode: '{masterTabMode}'
	},
	listeners: {
		render: 'onRefresh',
		collectdata: 'onCollectData'
	},

	title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.grundlagen.AnfrageGrundlagenSubTab|Inhalte/Bemerkungen##"),

	lazyItems: [
		{
			xtype: 'hdsmBemerkungEditDialog',
			lazyConfigName: 'bemerkungEditDialog'
		}
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'dataAnfrage',
			markEditableFields: true,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			scrollable: true,
			listeners: {
				validitychange: 'onFormValidityChange'
			},
			fieldDefaults: {
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll
			},
			items: [{
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				items: [{
					xtype: 'fieldset',
					flex: 2,
					margin: '0 0 16 0',
					padding: '15',
					scrollable: true,
					layout: {
						type: 'vbox'
					},
					items: [
						{
							xtype: 'bcDisplayField',
							labelStyle: 'padding-top: 0',
							fieldLabel: HDSM.i18n.text.TYP,
							metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.anfrageTyp,
							labelWidth: 180,
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.grundlagen.AnfrageGrundlagenSubTab|Anlass##"),
							metadata: HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.anlass,
							tooltipField: HDSM.modelGen.common.CommonLongAndStringOTOModel.metadata.text.name,
							defaultBindProperty: 'selection',
							listItemTooltip: false,
							forceSelection: true,
							queryCaching: false,
							editable: false,
							labelWidth: 180,
							width: 500,
							bind: {
								store: '{anlassComboStore}',
								modeBehavior: '{modifyFieldsModeBehavior}'
							},
							listeners: {
								change: 'onAnlassChange',
								expand: 'onAnlassComboExpand',
								collapse: 'onAnlassComboCollapse'
							}
						}
					]
				},
					// 	{
					// 	xtype: 'fieldset',
					// 	//title: HDSM.i18n.text.EINZUREICHENDE_UNTERLAGEN,
					// 	width: 375,
					// 	margin: '0 0 16 16',
					// 	items: [{
					// 		xtype: 'bcGridPanel',
					// 		hideHeaders: true,
					// 		reference: 'einzureichendeUnterlagenGrid',
					// 		height: 120,
					// 		margin: 0,
					// 		scrollable: true,
					// 		columns: function () {
					// 			const meta = HDSM.modelGen.anfrage.AnfrageCommentItemOTOModel.metadata,
					// 				getCol = BC.utils.ClassicGridUtils.getColumnByType,
					// 				gc = function (config) {
					// 					config.tooltip = config.text;
					// 					config.sortable = config.hideable = false;
					// 					return getCol(config);
					// 				};
					//
					// 			return [{
					// 				xtype: 'rownumberer',
					// 				width: 30
					// 			},
					// 				// gc({
					// 				// 	metadata: meta.dokumentenklasseName,
					// 				// 	sortable: false,
					// 				// 	menuDisabled: true,
					// 				// 	flex: 1,
					// 				// 	cellTooltip: true,
					// 				// 	style: {
					// 				// 		borderRightStyle: 'none'
					// 				// 	}
					// 				// }),
					// 				gc({
					// 					text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.grundlagen.AnfrageGrundlagenSubTab|Datum##"),
					// 					metadata: meta.datum,
					// 					width: 45,
					// 					renderer: 'pageCountLinkRenderer'
					// 				}),
					// 				gc({
					// 					text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.grundlagen.AnfrageGrundlagenSubTab|Benutzergruppe##"),
					// 					metadata: meta.benutzerGrpName
					// 				}),
					// 				// gc({
					// 				// 	text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.grundlagen.AnfrageGrundlagenSubTab|Benutzergruppe##"),
					// 				// 	metadata: meta.dokumentenklasseName,
					// 				// 	tooltip: '',
					// 				// 	width: 40,
					// 				// 	align: 'center',
					// 				// 	renderer: 'deleteBtnRenderer'
					// 				// })
					// 			]
					// 		},
					// 		bind: {
					// 			store: '{dokumentenpruefungenGridStore}'
					// 		}
					// 	}]
					// },
					// 	{
					// 	xtype: 'fieldset',
					// 	//title: HDSM.i18n.text.VORLAGEN_ZUM_DOWNLOAD,
					// 	width: 375,
					// 	margin: '0 0 16 16',
					// 	items: [{
					// 		xtype: 'bcGridPanel',
					// 		hideHeaders: true,
					// 		scrollable: true,
					// 		columns: function () {
					// 			return [{
					// 				xtype: 'rownumberer',
					// 				width: 30
					// 			}, BC.utils.ClassicGridUtils.getColumnByType({
					// 				metadata: HDSM.modelGen.aktionsmatrix.AmVorlagenZumDownloadItemOTOModel.metadata.vorlageDokumentAlias,
					// 				sortable: false,
					// 				menuDisabled: true,
					// 				flex: 1,
					// 				cellTooltip: true
					// 			}), BC.utils.ClassicGridUtils.getColumnByType({
					// 				metadata: HDSM.modelGen.aktionsmatrix.AmVorlagenZumDownloadItemOTOModel.metadata.idEvalNodeAlsSichtpruefung,
					// 				sortable: false,
					// 				menuDisabled: true,
					// 				width: 50,
					// 				renderer: 'onVorlageDownloadRender'
					// 			})]
					// 		},
					// 		bind: {
					// 			store: '{vorlagenZumDownloadGridStore}'
					// 		}
					// 	}]
					// },
				]
			},
				// 	{
				// 	xtype: 'fieldset',
				// 	scrollable: true,
				// 	items: [{
				// 		xtype: 'hdsmBemerkungenTab',
				// 		bind: {
				// 			idParent: '{idAnfrage}',
				// 			parentMode: '{masterTabMode}',
				// 			//permissionDefineCommentRecipient: '{permissions.' + HDSM.RechtMetadata.COMMON.DEFINE_COMMENT_RECIPIENT.name + '.permissionLevel}',
				// 			bemerkungenTabMode: BC.utils.BehaviorUtils.modes.edit,
				// 			//permissionWerKannSehen: '{permissions.' + HDSM.ManualRechtMetadata.ANFRAGE.OTHERS_BEHAVIOR.name + '.permissionLevel}',
				// 			benutzerGrpName: '{benutzerGrpName}',
				// 			benutzer: '{benutzer}',
				// 			title: null
				// 		},
				// 		viewModel: {
				// 			data: {
				// 				idParentName: 'idParent',
				// 				bemerkungBaseUrl: 'anfrage6',
				// 				//resultPropName: HDSM.modelGen.anfrage.AnfrageInfoITOModel.metadata.bemerkungList.name
				// 			}
				// 		}
				// 	}]
				// }

				{
					xtype: 'bcGridPanel',
					reference: 'bemerkungGridPanel',
					bind: {
						selection: '{bemerkungSelectedGridRecord}',
						store: '{bemerkungenGridStore}'
					},
					gridConfig: null,
					listeners: {
						itemdblclick: 'onEditBemerkung',
						selectionchange: 'onSelectionChange',
						// cellclick: 'onBemerkungenCellClick'
					},
					tbar: [
						BC.component.Button.createButtonNew(
							{
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
								text: undefined,
								handler: 'onNewBemerkung'
							}
						),
						BC.component.Button.createButtonDelete(
							{
								text: undefined,
								handler: 'onDeleteBemerkung',
								bind: {
									modeBehavior: '{mbBemerkungModify}'
								},
							}
						),
						BC.component.Button.createButtonEdit(
							{
								text: undefined,
								handler: 'onEditBemerkung',
								bind: {
									modeBehavior: '{mbBemerkungModify}'
								},
							}
						),
						BC.component.Button.createButtonDetail(
							{
								disabled: true,
								bind: { disabled: '{!bemerkungSelectedGridRecord}' },
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
								text: undefined,
								handler: 'onViewBemerkung'
							}
						),
						'->'
					],
					columns: function () {
						const itemOTO = HDSM.modelGen.anfrage.AnfrageCommentItemOTOModel.metadata,
							getCol = BC.utils.ClassicGridUtils.getColumnByType,
							//controller = this.lookupController(),
							//vm = this.lookupViewModel();

							columns = [{ xtype: 'bcRowNumbererColumn' },
								getCol({
									text: BC.i18n.text.common.common.date.TITLE,
									tooltip: BC.i18n.text.common.common.date.TITLE,
									metadata: itemOTO.datum,
									format: BC.utils.DateUtils.formats.DATE_TIME,
									cellTooltip: true
								}),
								getCol({
									text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$grid.col.label|Benutzergruppe##"),
									tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$grid.col.label|Benutzergruppe##"),
									metadata: itemOTO.benutzerGrpName,
									cellTooltip: true,
									width: 110
								}),
								getCol({
									text: BC.i18n.text.common.grid.col.user.TITLE,
									tooltip: BC.i18n.text.common.grid.col.user.TITLE,
									metadata: itemOTO.createUserFullName,
									cellTooltip: true
								}),
								// getCol({
								// 	text: HDSM.i18n.text.common.grid.col.hdl.TITLE,
								// 	tooltip: HDSM.i18n.text.common.grid.col.hdl.TITLE,
								// 	metadata: HDSM.modelGen.kfz.comment.KfzCommentItemOTOModel.metadata.hnummer,
								// 	cellTooltip: true,
								// 	bind: { hidden: '{!isHdlColumnVisible}' }
								// }),
								getCol({
									text: BC.i18n.text.common.grid.col.note.TITLE,
									tooltip: BC.i18n.text.common.grid.col.note.TITLE,
									metadata: itemOTO.bemerkung,
									cellTooltip: true,
									width: 280
								}),
								getCol({
									text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$grid.col.label|Sichtbar für##"),
									tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$grid.col.label|Sichtbar für##"),
									metadata: itemOTO.werKannSehen,
									cellTooltip: true,
									width: 100,
								bind: { hidden: '{!isWerKannSehenEnabled}' }
							}),
							getCol({
								text: BC.i18n.text.common.field.document.LABEL,
								tooltip: BC.i18n.text.common.field.document.LABEL,
								metadata: itemOTO.document,
								width: 180,
								renderer: 'documentColumnRenderer'
							}),
							getCol({
								xtype: 'bcBooleanIconColumn',
								nullCls: '',
								text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$grid.col.label|Gelesen ich##"),
								tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$grid.col.label|Gelesen ich##"),
								metadata: itemOTO.istGelesen,
								bind: { hidden: '{!isDefineCommentRecipientEnabled}' },
								width: 95,
								defaultRenderer: function (value, metadata) {
									let iconCls = this.trueCls;

									if (this.nullCls !== undefined && Ext.isEmpty(value)) {
										iconCls = this.nullCls;
									} else if (value === 'false' || !value) {
										iconCls = this.falseCls;
									}

									if (value != null) {
										metadata.tdCls = 'bc-editable-cell';
									}

									return `<i class="${iconCls}"></i>`;
								}
							}),
							getCol({
								nullCls: '',
								text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$grid.col.label|Gelesen alle##"),
								tooltip: BC.i18n.Localizator.createKey("HDSM.i18n", "$$grid.col.label|Gelesen alle##"),
								metadata: itemOTO.istGelesenAlle,
								bind: { hidden: '{!isDefineCommentRecipientEnabled}' },
								width: 105
							})
						];
						return columns;
					}
				}
			]
		}
	]
});