/**
 * Planer Ausnahmegenehmigung Dialog
 *
 * @author Ladislav Solana
 * @since 21-Feb-19
 */

Ext.define('HDSM.view.planer.detail.PlanerAusnahmegenehmigungDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.hdsmPlanerAusnahmegenehmigungDialog',

	requires: [
		'BC.modelGen.KeyValueOTOModel',
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'Ext.layout.container.HBox',
		'Ext.toolbar.Fill',
		'Ext.form.field.Radio',
		'BC.component.form.TextArea',
		'BC.component.form.DateField',
		'BC.component.form.ComboBox',
		'BC.component.form.DisplayField',
		'BC.component.form.NumberField',
		'BC.utils.BehaviorUtils',
		'HDSM.i18n',
		'HDSM.component.Button',
		'HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel',
		'HDSM.view.planer.detail.PlanerAusnahmegenehmigungDialogController',
		'HDSM.view.planer.detail.PlanerAusnahmegenehmigungDialogViewModel'
	],

	uses: [
		'BC.component.form.KeyValueCombo'
	],

	viewModel: {
		type: 'hdsmPlanerAusnahmegenehmigungDialogViewModel'
	},

	controller: 'hdsmPlanerAusnahmegenehmigungDialogController',

	autoHeight: true,
	closable: true,
	layout: 'fit',
	modal: true,
	width: 1024,
	maxHeight: 768,
	modeHolder: true,
	validateOnShow: true,
	listeners: {
		render: 'onRender',
	},

	bind: {
		title: HDSM.i18n.text.lwplaner.ausnahmegenehmigung.label.AUSNAHMEGENEHMIGUNG + '  {ausnahmegenehmigungData.' +
			HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel.metadata.idAusnahmegenehmigung.name + '}',
		mode: '{ausnahmegenehmigungMode}'
	},
	form: {
		xtype: 'bcFormPanel',
		margin: 0,
		padding: 0,
		autoScroll: true,
		bindToRecord: 'ausnahmegenehmigungData',
		reference: 'detailForm',
		markEditableFields: true,
		trackResetOnLoad: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			'->',
			HDSM.component.Button.createButtonSave({
				// bind: {
				// 	behavior: '{behaviorSaveAusnahmegenehmigung}'
				// },
				formBind: true,
				handler: 'onSave'
			}),
			HDSM.component.Button.createButtonCancel({
				handler: 'onCancel'
			}),
			HDSM.component.Button.createButtonEdit({
				bind: {
					modeBehavior: '{modeBehaviorEditAusnahmegenehmigung}'
				},
				handler: 'onEdit',
			}),
			HDSM.component.Button.createButtonClose({
				handler: 'onCancel'
			}),

		],

		fieldDefaults: {
			labelWidth: 130,
			bindOn: 'both',
			margin: '0 0 10 0'
		},

		items: [
			{
				xtype: 'container',
				layout: {
					type: 'vbox'
				},
				cls: '',
				items: [
					{
						xtype: 'bcDisplayField',
						cls: 'label-erstellt',
						fieldLabel: HDSM.i18n.text.ERSTELLT_DURCH,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForCreateOnly,
						metadata: HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel.metadata.erstelltDurch
					},
					{
						xtype: 'bcDisplayField',
						cls: 'label-erstellt',
						fieldLabel: HDSM.i18n.text.ERSTELLT_AM,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForCreateOnly,
						metadata: HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel.metadata.erstelltAm
					},
					{
						xtype: 'radiofield',
						boxLabel: HDSM.i18n.text.FUR_STICHTAGMESSUNG__MONATSERGEBNISSE_GESAMT_,
						reference: 'radioFieldStichtagMessung',
						itemId: 'rfStichtagmessung',
						name: 'messung',
						defaultBindProperty: null,
						listeners: {
							change: 'onCheck',
						},
						bind: {
							modeBehavior: '{stichtagmessungModeBehavior}',
							value: '{stichtagmessungValueFormula}'
						}
					},
					{
						xtype: 'container',
						margin: '0 0 0 40',
						layout: {
							type: 'hbox'
						},
						bind: {
							hidden: '{isStichtagComponentsHidden}'
						},
						items: [
							{
								xtype: 'bcComboBox',
								fieldLabel: HDSM.i18n.text.ZEITRAUM_VON___BIS,
								reference: 'zeitraumVon',
								cls: 'label-combobox',
								displayField: BC.modelGen.KeyValueOTOModel.metadata.text.name,
								valueField: BC.modelGen.KeyValueOTOModel.metadata.id.name,
								queryMode: 'local',
								forceSelection: true,
								editable: false,
								width: 320,
								bind: {
									store: '{zeitraumVonStore}',
									value: '{zeitraumVon}',
									modeBehavior: '{stichtagmessungComponentsModeBehavior}'
								},
								listeners: {
									select: 'onCheckZeitraum'
								},
								excludeForm: true
							},
							{
								xtype: 'bcDisplayField',
								cls: 'display-field-hyphen',
								value: '-',
								excludeForm: true
							},
							{
								xtype: 'bcComboBox',
								defaultBindProperty: null,
								cls: 'label-combobox',
								displayField: BC.modelGen.KeyValueOTOModel.metadata.text.name,
								valueField: BC.modelGen.KeyValueOTOModel.metadata.id.name,
								reference: 'zeitraumBisComboBox',
								queryMode: 'local',
								forceSelection: true,
								editable: false,
								width: 200,
								bind: {
									store: '{zeitraumBisStore}',
									value: '{zeitraumBis}',
									modeBehavior: '{stichtagmessungComponentsModeBehavior}'
								},
							},
						]
					},
					{
						xtype: 'radiofield',
						boxLabel: HDSM.i18n.text.FUR_AKTUELLE_MESSUNG_NACH_MODELLGRUPPE,
						reference: 'radioFieldGruppeMessung',
						itemId: 'rfGruppeMessung',
						name: 'messung',
						defaultBindProperty: null,
						listeners: {
							change: 'onCheck',
						},
						bind: {
							modeBehavior: '{gruppeMessungModeBehavior}',
							value: '{gruppeMessungValueFormula}'
						}
					},
					{
						xtype: 'container',
						margin: '0 0 0 40',
						defaults: {
							width: 527,
						},
						items: [
							{
								xtype: 'bcKeyValueCombo',
								fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$Anfrage##"),
								metadata: HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel.metadata.idAnfrage,
								cls: 'label-combobox',
								forceSelection: true,
								minChars: 3,
								//allowBlank: false,
								autoLoadOnValue: true,
								bind: {
									store: '{anfrageStore}',
									modeBehavior: '{gruppeMessungComponentsModeBehavior}'
								},
								listeners: {
									select: 'onAnfrageSelected'
								}
							},

							{
								xtype: 'bcKeyValueCombo',
								fieldLabel: HDSM.i18n.text.MODELLGRUPPE,
								metadata: HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel.metadata.idModellSet,
								cls: 'label-combobox',
								queryMode: 'local',
								forceSelection: true,
								editable: false,
								allowBlank: false,
								bind: {
									store: '{gruppeStore}',
									modeBehavior: '{gruppeMessungComponentsModeBehavior}'
								},
								listeners: {
									//select: 'onRefresh'
								}
							},
							{
								xtype: 'container',
								layout: {
									type: 'hbox'
								},
								items: [
									{
										xtype: 'bcDateField',
										fieldLabel: HDSM.i18n.text.VON___BIS,
										clearOnSubmit: false,
										format: 'd.m.Y',
										reference: 'dateFieldVon',
										metadata: HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel.metadata.modellSetVon,
										listeners: {
											change: 'onChangeDateFieldVon'
										},
										allowBlank: false,
										bind: {
											modeBehavior: '{gruppeMessungComponentsModeBehavior}',
											minValue: '{dateFieldVonMinDateFormula}',
											maxValue: '{dateFieldMaxDateFormula}',
										},
									},
									// {
									// 	xtype: 'bcDisplayField',
									// 	cls: 'display-field-hyphen',
									// 	value: '-',
									// 	allowBlank: false,
									// 	excludeForm: true
									// },
									{
										xtype: 'bcDateField',
										reference: 'dateFieldBis',
										metadata: HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel.metadata.modellSetBis,
										fieldLabel: '-',
										labelWidth: '1em',
										labelSeparator: '',
										listeners: {
											change: 'onChangeDateFieldBis'
										},
										clearOnSubmit: false,
										allowBlank: false,
										bind: {
											modeBehavior: '{gruppeMessungComponentsModeBehavior}',
											minValue: '{dateFieldBisDateFormula}',
											maxValue: '{dateFieldMaxDateFormula}',
										},
									},
								]
							},
							{
								xtype: 'bcNumberField',
								fieldLabel: HDSM.i18n.text.ANZAHL_FZG,
								metadata: HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel.metadata.modellSetAnzahlFzg,
								allowBlank: false,
								bind: {
									modeBehavior: '{gruppeMessungComponentsModeBehavior}'
								},
								width: 200
							},
						]
					},
					{
						xtype: 'bcTextArea',
						metadata: HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel.metadata.begruendung,
						labelAlign  : 'top',
						fieldLabel: HDSM.i18n.text.text.common.field.label.BEGRUENDUNG,
						bind: {
							modeBehavior: '{begruendungModeBehavior}'
						},
						//listeners: { change: 'onChangeBegruendungAusnahmegenehmigung' },
						allowBlank: false,
						blankText: 'The textarea is blank',
						msgTarget: 'side',
						value: '',
						width: 994,
						height: 290,
						flex: 1
					},
				]
			}
		]
	}
});
