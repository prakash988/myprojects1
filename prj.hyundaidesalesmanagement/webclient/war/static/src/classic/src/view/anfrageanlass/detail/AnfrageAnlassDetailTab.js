/**
 * AnfrageAnlass detail tab
 *
 * @author Jakub Moravec
 * @since 10.8.2020
 */
Ext.define('HDSM.view.anfrageanlass.detail.AnfrageAnlassDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmAnfrageAnlassDetailTab',

	requires: [
		'BC.component.DialogWindow',
		'BC.component.form.BooleanCombo',
		'BC.component.form.ComboBox',
		'BC.component.form.DisplayField',
		'BC.component.form.DisplayField',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.component.grid.GridPanel',
		'BC.component.form.CheckBox',
		'BC.component.form.FormPanel',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'HDSM.i18n',
		'HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel',
		'HDSM.view.anfrageanlass.detail.AnfrageAnlassDetailTabController',
		'HDSM.view.anfrageanlass.detail.AnfrageAnlassDetailTabViewModel'
	],

	uses: [
		'BC.component.form.TextArea',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.DateUtils',
		'Ext.form.field.Tag',
		'HDSM.EnumMetadata',
		'HDSM.IconClassMap',
		'HDSM.component.Button',
		'HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel'
	],

	controller: 'hdsmAnfrageAnlassDetailTabController',
	viewModel: { type: 'hdsmAnfrageAnlassDetailTabViewModel' },

	cls: 'header-menu-detail',
	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	listeners: {
		render: 'onRefresh'
	},

	title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Anfrage-Anlass Detail##"),

	modeHolder: true,
	bind: {
		mode: '{masterTabMode}'
	},

	bbar: ['->',
		HDSM.component.Button.createButtonEdit({
			handler: 'onEdit',
			hidden: true,
			bind: {
				modeBehavior: '{mbEditButton}'
			}
		}),
		HDSM.component.Button.createButtonSave({
			formBind: true,
			handler: 'onSaveBtn',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		HDSM.component.Button.createButtonCancel({
			handler: 'onCancel',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	lazyItems: [
		{
			xtype: 'bcDialogWindow',
			lazyConfigName: 'loesungDialog',
			layout: 'fit',
			modal: true,
			constrain: true,
			modeHolder: true,
			bind: {
				title: '{loesungDialogTitle}',
				mode: '{loesungDialogMode}'
			},
			listeners: {
				render: 'onLoesungDialogRender'
			},
			items: [{
				xtype: 'bcFormPanel',
				bindToRecord: 'selectedLoesung',
				markEditableFields: true,
				layout: 'vbox',
				defaults: {
					labelWidth: 120,
					width: 600,
					flex: 1,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
				},
				items: [{
					xtype: 'bcTextField',
					fieldLabel: BC.i18n.text.common.field.bezeichnung.LABEL,
					metadata: HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata.bezeichnung,
					bind: {
						modeBehavior: '{loesungTextsModeBehavior}'
					}
				}, {
					xtype: 'bcLocalizedEnumCombo',
					enumName: HDSM.EnumMetadata.anfrage.AnfrageAnlassLoesungTyp.systemName,
					fieldLabel: HDSM.i18n.text.TYP,
					metadata: HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata.typ,
					defaultBindProperty: 'selection',
					editable: false,
					bind: {
						modeBehavior: '{loesungTextsModeBehavior}'
					}
				}, {
					xtype: 'bcTextArea',
					fieldLabel:  BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Inhalt##"),
					metadata: HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata.beschreibung,
					labelStyle: 'vertical-align:top;padding-top:5px;',
					height: 150,
					bind: {
						modeBehavior: '{loesungTextsModeBehavior}'
					}
				}, {
					xtype: 'bcCheckBox',
					fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Default##"),
					metadata: HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata.istDefault
				}, {
					xtype: 'bcCheckBox',
					fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Aktiv##"),
					metadata: HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata.aktiv,
					bind: {
						modeBehavior: '{loesungAktivModeBehavior}'
					}
				}],
				buttons: [
					BC.component.Button.createButtonOk({
						modeBehavior: null,
						formBind: true,
						handler: 'onLoesungDialogOk'
					}),
					BC.component.Button.createButtonCancel({
						modeBehavior: null,
						handler: 'onLoesungDialogCancel'
					})]
			}]
		}],

	items: [{
		xtype: 'bcFormPanel',
		margin: 0,
		padding: 0,
		flex: 1,
		bindToRecord: 'anfrageDetailData',
		markEditableFields: true,
		fieldDefaults: {
			flex: 1,
			labelStyle: 'vertical-align: middle;',
			hideEmptyLabel: true,
			// bind: {
			// 	modeBehavior: '{mbDefineFields}'
			// }
		},

		items: [
			{
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch',
				},
				flex: 1,
				defaults: {
					xtype: 'fieldset',
					flex: 1,
					margin: '5 5 0 0',
					defaults: {
						bind: {
							modeBehavior: '{mbDefineFields}'
						}
					}
				},
				items: [
					{
						maxWidth: 400,
						title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Allgemeine Daten##"),
						items: [
							{
								xtype: 'bcLocalizedEnumCombo',
								fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Anfrage-typ##"),
								enumName: HDSM.EnumMetadata.anfrage.AnfrageTypProgramCode.systemName,
								metadata: HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.anfrageTypProgramCode,
							},
							{
								xtype: 'bcTextField',
								fieldLabel: BC.i18n.text.common.field.bezeichnung.LABEL,
								metadata: HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.bezeichnung
							},

							{
								xtype: 'bcCheckBox',
								fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Aktiv##"),
								metadata: HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.aktiv,
								bind: {
									modeBehavior: '{mbFields}'
								}
							},

							{
								xtype: 'fieldcontainer',
								fieldLabel: HDSM.i18n.text.ERSTELLT_DURCH,
								layout: 'hbox',

								items: [
									{
										xtype: 'bcDisplayField',
										fieldLabel: null,
										hideEmptyLabel: true,
										flex: 0,
										metadata: HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.createUserFullName
									},
									{
										xtype: 'component',
										width: 17,
									},
									{
										xtype: 'bcDisplayField',
										fieldLabel: null,
										hideEmptyLabel: true,
										format:BC.utils.DateUtils.formats.DATE_TIME,
										metadata: HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.createDate
									}
								]
							},
							{
								xtype: 'fieldcontainer',
								fieldLabel: HDSM.i18n.text.text.common.field.label.GEAENDERT_DURCH,
								layout: 'hbox',
								defaults: {
									margin: '15 0 15 0'
								},
								items: [
									{
										xtype: 'bcDisplayField',
										fieldLabel: null,
										hideEmptyLabel: true,
										flex: 0,
										metadata: HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.benutzerAlsVorbereitet
									},
									{
										xtype: 'component',
										width: 17,
									},
									{
										xtype: 'bcDisplayField',
										fieldLabel: null,
										hideEmptyLabel: true,
										format:BC.utils.DateUtils.formats.DATE_TIME,
										metadata: HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.datumVorbereitet
									}
								]
							}
						]
					}, {
						title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Zuständigkeit/Sichtbarkeit##"),
						defaults: {
							labelWidth: 240,
							defaultBindProperty: 'selection',
							width: '100%',
								bind: {
									modeBehavior: '{mbDefineFields}'
								}
						},
						items: [
							{
								xtype: 'tagfield',
								reference: 'erstellungList',
								fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Erstellung##"),
								metadata: HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.erstellungList,
								allowBlank: false,
								defaultBindProperty: 'selection',
								//filterPickList: true,
								bind: {
									store: '{erstellungComboStore}'
								}
							},
							{
								xtype: 'bcComboBox',
								fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Sichtbarkeit##"),
								metadata: HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.sichtbarkeit,
								allowBlank: false,
								defaultBindProperty: 'selection',
								bind: {
									store: '{sichtbarkeitComboStore}',

									// HMDSMS-726 1) : In Anfrage-Anlass combobox "Sichtbarkeit" (see screenshot 01) please make it for now not editable an "INT" by default. Since there are currently no dealers involved
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
								},
							},
							{
								xtype: 'bcComboBox',
								fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Zuständig (Default)##"),
								metadata: HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.benutzerGrpAlsZustDefault,
								bind: {
									store: '{zustandigComboStore}'
								},
							},
							{
								xtype: 'tagfield',
								reference: 'bearbeitungList',
								fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Bearbeitung##"),
								metadata: HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.bearbeitungList,
								allowBlank: false,
								bind: {
									store: '{bearbeitungComboStore}'
								}
							},
							{
								xtype: 'tagfield',
								reference: 'einzelfreigabeList',
								fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Notwendige Freigabe (bei Kulanz)##"),
								metadata: HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.einzelfreigabeList,
								allowBlank: false,
								bind: {
									store: '{einzelfreigabComboStore}'
								}
							},
							{
								xtype: 'bcComboBox',
								fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Umsetzung/Erledigt##"),
								metadata: HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.benutzerGrpAlsZustFreig,
								bind: {
									store: '{umsetzungComboStore}'
								},
							},
						]
					}]
			},

			{
				xtype: 'fieldset',
				flex: 1,
				title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Textbausteinene##"),
				items: [
					{
						xtype: 'bcGridPanel',
						dockedItems: [{
							xtype: 'toolbar',
							dock: 'top',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							items: [
								BC.component.Button.createButtonNew(
									{
										handler: 'onNewLoesung',
										modeBehavior: null,
										text: null
									}
								),
								BC.component.Button.createButtonDelete(
									{
										handler: 'onDeleteLoesung',
										modeBehavior: null,
										disabled: true,
										text: null,
										bind: {
											disabled: '{loesungDeleteButtonDisabled}'
										}
									}
								),
								BC.component.Button.createButtonEdit(
									{
										handler: 'onEditLoesung',
										//iconCls: 'icon-button-detailGrid-edit',
										modeBehavior: null,
										disabled: true,
										text: null,
										bind: {
											disabled: '{!selectedLoesung}'
										}
									}
								)
							]
						}],
						bind: {
							store: '{loesungGridStore}',
							modeBehavior: '{mbFields}',
							selection: '{selectedLoesung}'
						},
						columns: function () {
							const meta = HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata;
							const getCol = BC.utils.ClassicGridUtils.getColumnByType;
							return [
								getCol({
									text: HDSM.i18n.text.TYP,
									metadata: meta.typ,
								}),
								getCol({
									text: BC.i18n.text.common.grid.col.bezeichnung.TITLE,
									metadata: meta.bezeichnung,
								}),
								getCol({
									text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Inhalt##"),
									flex: 1,
									metadata: meta.beschreibung,
								}),
								getCol({
									text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Default##"),
									metadata: meta.istDefault,
									iconMapper: HDSM.IconClassMap,
									iconOnly: true,
									filter: {
										xtype: 'bcBooleanCombo',
										iconMapper: HDSM.IconClassMap,
										addEmptyValue: true
									}
								}),
								getCol({
									text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrageanlass.detail.AnfrageAnlassDetailTab|Aktiv##"),
									metadata: meta.aktiv,
									iconMapper: HDSM.IconClassMap,
									iconOnly: true,
									filter: {
										xtype: 'bcBooleanCombo',
										iconMapper: HDSM.IconClassMap,
										addEmptyValue: true
									}
								})

							]
						}
					}
				]
			}
		]
	}]
});
