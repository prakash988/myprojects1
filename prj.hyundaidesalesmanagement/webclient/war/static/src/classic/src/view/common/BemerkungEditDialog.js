/**
 * View for edit dialog of "Bemerkungen" grid according to documentation https://confluence.bcpraha.com/display/SDV/Common+-+doc
 *
 * @author martin.princ
 * @since 9.12.2015
 */
Ext.define('HDSM.view.common.BemerkungEditDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.hdsmBemerkungEditDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.HiddenField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.RadioGroup',
		'BC.component.form.TextArea',
		'BC.component.multiselector.MultiSelector',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'HDSM.EnumMetadata',
		'HDSM.component.form.FileUploadField',
		'HDSM.i18n',
		'HDSM.modelGen.common.CommonCommentInfoITOModel',
		'HDSM.modelGen.common.CommonCommentItemOTOModel',
		'HDSM.modelGen.common.CommonLongAndStringOTOModel',
		'HDSM.modelGen.common.CommonSimpleCommentItemOTOModel',
		'HDSM.view.common.BemerkungEditDialogController',
		'HDSM.view.common.BemerkungEditDialogViewModel'
	],

	uses: [
		'BC.i18n',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'HDSM.modelGen.common.CommonEmpfaengerItemOTOModel'
	],

	title: '-',

	modal: true,
	constrain: true,
	modeHolder: true,
	autoForceMode: true,
	closeAction: 'hide',
	resetOnShow: false,

	viewModel: {
		type: 'hdsmBemerkungEditDialogViewModel'
	},
	controller: 'hdsmBemerkungEditDialogController',

	bind: {
		mode: '{bemerkungDialogMode}',
		title: '{bemerkungDialogTitle}'
	},

	listeners: {
		show: 'onShow',
	},

	form: {
		xtype: 'bcFormPanel',
		minHeight: 200,
		minWidth: 600,
		reference: 'bemerkungDialogForm',
		trackResetOnLoad: false,
		markEditableFields: true,
		bindToRecord: 'bemerkungSelectedGridRecord',
		publishes: {
			rendered: true
		},
		layout: {
			type: 'hbox',
			align: 'stretch'
		},
		buttons: [
			'->',
			BC.component.Button.createButtonSave({
				handler: 'onBemerkungDialogSave',
				modeBehavior: undefined,
				bind: { hidden: '{!isSaveBtnVisible}' },
				formBind: true
			}),
			BC.component.Button.createButtonClose({
				handler: 'onBemerkungDialogClose',
				bind: { modeBehavior: '{closeBemerkungBtnBehavior}' },
				hidden: true
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onBemerkungDialogClose',
				bind: { modeBehavior: '{cancelBemerkungBtnBehavior}' }
			})
		],
		items: [{
			xtype: 'container',
			width: 600,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			defaults: {
				labelWidth: 70
			},
			items: [
				{
					xtype: 'bcHiddenField',
					value: null,
					metadata: HDSM.modelGen.common.CommonCommentInfoITOModel.metadata.idBemerkung
				}, {
					xtype: 'bcHiddenField',
					metadata: HDSM.modelGen.common.CommonCommentInfoITOModel.metadata.changeTimestamp
				},


				// {
				// 	xtype: 'bcRadioGroup',
				// 	vertical: true,
				// 	columns: 1,
				// 	defaults: {
				// 		defaultBindProperty: null,
				// 		padding: 10
				// 	},
				// 	dataPropertyName: 'id',
				// 	bind: {
				// 		value: '{newBemerkungMode}'
				// 	},
				// 	//metadata: HDSM.modelGen.common.CommonCommentInfoITOModel.metadata.recipientType,
				// 	items: [{
				// 		boxLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$common.BemerkungEditDialog|Bemerkung zu einer bereits bestehenden Anfrage erfassen##"),
				// 		inputValue: 0,
				// 		bind: {
				// 			//modeBehavior: '{empfaengerRadioGroupBehavior}'
				// 		},
				// 		listeners: {
				// 			//change: 'onRadioGroupChange'
				// 		}
				// 	}, {
				// 		boxLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$common.BemerkungEditDialog|Neue Anfrage anlegen und Bemerkung dazu erfassen##"),
				// 		inputValue: 1,
				// 		bind: {
				// 			//modeBehavior: '{empfaengerRadioGroupBehavior}'
				// 		},
				// 		listeners: {
				// 			//change: 'onRadioGroupChange'
				// 		}
				// 	}]
				// },
				// {
				// 	xtype: 'bcKeyValueCombo',
				// 	//labelWidth: 100,
				// 	//reference: 'werKannSehenCombo',
				// 	fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$common.BemerkungEditDialog|Anfrage typ##"),
				// 	metadata: HDSM.modelGen.common.CommonCommentInfoITOModel.metadata.werKannSehen,
				// 	allowBlank: false,
				// 	editable: false,
				// 	defaultBindProperty: 'selection',
				// 	bind: {
				// 		//modeBehavior: '{werKannSehenModeBehavior}',
				// 		store: '{anfrageStore}'
				// 	},
				// 	listeners: {
				// 		//select: 'onwerKannSehenSelect'
				// 	}
				// },
				// {
				// 	xtype: 'fieldset',
				// 	layout: {
				// 		type: 'vbox',
				// 		align: 'stretch'
				// 	},
				// 	flex: 1,
				// 	items: [
				// 		{
				// 		xtype: 'bcTextArea',
				// 		fieldLabel: BC.i18n.text.common.field.note.LABEL,
				// 		metadata: HDSM.modelGen.common.CommonSimpleCommentItemOTOModel.metadata.bemerkung,
				// 		defaultBindProperty: null,
				// 		padding: '5 0 5 0',
				// 		flex: 1,
				// 		bind: {
				// 			modeBehavior: '{modifyFieldsModeBehavior}',
				// 			value: '{loesung}'
				// 		}
				//}]
				//},
				{
					xtype: 'bcTextArea',
					labelWidth: 100,
					labelStyle: 'vertical-align:top;padding-top:5px;',
					fieldLabel: BC.i18n.text.common.field.note.LABEL,
					metadata: HDSM.modelGen.common.CommonSimpleCommentItemOTOModel.metadata.bemerkung,
					bind: {
						modeBehavior: '{modifyFieldsModeBehavior}',
						//modeBehavior: '{permissionModificationBehavior}'
					},
					allowBlank: true,
					height: 310
				}, {
					xtype: 'hdsmFileUploadField',
					fieldLabel: BC.i18n.text.common.field.document.LABEL,
					metadata: HDSM.modelGen.common.CommonCommentItemOTOModel.metadata.document,
					reference: 'fileUpload',
					labelWidth: 100,
					bind: {
						modeBehavior: '{modifyFieldsModeBehavior}'
						// 	modeBehavior: '{permissionUploadBehavior}',
					}
				},
				// {
				// 	xtype: 'bcCheckBox',
				// 	labelWidth: 100,
				// 	reference: 'istGelesen',
				// 	fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$form.field.label.Gelesen||Gelesen##"),
				// 	metadata: HDSM.modelGen.common.CommonCommentInfoITOModel.metadata.istGelesen,
				// 	bind: {
				// 		modeBehavior: '{istGelesenBehavior}'
				// 	},
				// 	//support for null value
				// 	value: null,
				// 	objectValue: null,
				// 	setValue: function (v) {
				// 		this.objectValue = v;
				// 		BC.component.form.CheckBox.prototype.setValue.apply(this, arguments);
				// 	},
				// 	getSubmitValue: function () {
				// 		if (this.objectValue === null) {
				// 			return null;
				// 		}
				// 		return BC.component.form.CheckBox.prototype.getSubmitValue.call(this);
				// 	}, listeners: {
				// 		change: 'onChangeIstGelesen'
				// 	}
				// },
				// {
				// 	xtype: 'bcLocalizedEnumCombo',
				// 	reference: 'quelleCombo',
				// 	queryCaching: false,
				// 	editable: false,
				// 	labelWidth: 100,
				// 	defaultBindProperty: 'selection',
				// 	fieldLabel: HDSM.i18n.text.vorgang.field.speicherort.LABEL,
				// 	enumName: HDSM.EnumMetadata.vorgang.AntragKfzQuelle.systemName,
				// 	allowBlank: false,
				// 	metadata: HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata.quelle,
				//
				// 	publishes: {
				// 		hidden: true,
				// 		value: true
				// 	},
				// 	listeners: {
				// 		select: 'onQuelleComboSelect'
				// 	},
				// 	bind: {
				// 		modeBehavior: '{mbQuelleCombo}'
				// 	}
				// }
			]
		},
			{
				xtype: 'container',
				//width: 600,
				style: 'padding-left:10px;',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				// defaults: {
				// 	labelWidth: 70
				// },
				items: [

					{
						xtype: 'bcKeyValueCombo',
						labelWidth: 100,
						reference: 'werKannSehenCombo',
						fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$form.field.label.SICHTBAR_FUER||Sichtbar für##"),
						metadata: HDSM.modelGen.common.CommonCommentInfoITOModel.metadata.werKannSehen,
						allowBlank: false,
						editable: false,
						defaultBindProperty: 'selection',
						bind: {
							//modeBehavior: '{werKannSehenModeBehavior}',
							modeBehavior: '{modifyFieldsModeBehavior}',
							store: '{werKannSehenStore}'
						},
						listeners: {
							select: 'onwerKannSehenSelect'
						}
					},
					{
						xtype: 'panel',
						bodyStyle: 'background:#f1f1f1',
						//style: 'padding-left:10px;',
						margin: 0,
						border: false,
						width: 320,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						// bind: {
						// 	hidden: '{!empfaengerPanelBehavior.visible}',
						// 	disabled: '{empfaengerPanelBehavior.disabled}'
						// },
						//disable is solved with the help of grid buttons
						items: [{
							xtype: 'bcRadioGroup',
							vertical: true,
							columns: 1,
							defaults: {
								defaultBindProperty: null,
								padding: 10
							},
							dataPropertyName: 'id',
							metadata: HDSM.modelGen.common.CommonCommentInfoITOModel.metadata.recipientType,
							bind: {
								modeBehavior: '{modifyFieldsModeBehavior}'
							},
							items: [{
								boxLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$form.field.label.bemerkungFuerEmpfaenger||Lesebestätigung anfordern##"),
								inputValue: HDSM.EnumMetadata.common.CommentRecipientType.constants.BEMERKUNG_FUER_EMPFAENGER.name,
								bind: {
									//modeBehavior: '{empfaengerRadioGroupBehavior}'
								},
								listeners: {
									change: 'onRadioGroupChange',
								}
							}, {
								boxLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$form.field.label.bemerkungNurFuerMich||Keine Lesebestätigung anfordern##"),
								inputValue: HDSM.EnumMetadata.common.CommentRecipientType.constants.BEMERKUNG_NUR_FUER_MICH.name,
								bind: {
									//modeBehavior: '{empfaengerRadioGroupBehavior}'
								},
								listeners: {
									change: 'onRadioGroupChange'
								}
							}]
						},
							{
								xtype: 'bcMultiSelector',
								title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$form.field.label.empfaengerListe||Empfänger-Liste##"),
								height: 220,
								selectToolConfig: BC.component.Button.createButtonChoose({
									handler: function () {
										this.lookupController().onShowEmpfaenderListSearch(this);
									},
									bind: {
										modeBehavior: '{empfaengerMultiselectBehavior}'
									}
								}),
								search: {
									field: HDSM.modelGen.common.CommonLongAndStringOTOModel.metadata.text.name,
									bind: {
										store: '{empfaengerSearchStore}'
									}
								},
								bind: {
									store: '{empfaengerGridStore}'
								},
								columns: [
									BC.utils.ClassicGridUtils.getColumnByType({
										text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$form.field.label.empfaenger||Empfänger##"),
										metadata: HDSM.modelGen.common.CommonEmpfaengerItemOTOModel.metadata.text,
										flex: 1,
									}),
									BC.utils.ClassicGridUtils.getColumnByType({
										text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$form.field.label.gelesen||Gelesen##"),
										metadata: HDSM.modelGen.common.CommonEmpfaengerItemOTOModel.metadata.isRead,
										width: 80
									})
								]
							}
						]
					}
				]
			}

		]
	}
});
