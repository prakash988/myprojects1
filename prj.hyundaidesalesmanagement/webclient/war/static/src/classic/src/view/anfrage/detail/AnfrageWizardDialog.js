/**
 * Anfrage wizard dialog
 *
 * @author roman.klimes
 * @since 13.03.2023
 */
Ext.define('HDSM.view.anfrage.detail.AnfrageWizardDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.hdsmAnfrageWizardDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.ComboBox',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.RadioGroup',
		'BC.component.form.TextArea',
		'BC.i18n',
		'BC.view.tab.SlaveTabPanel',
		'Ext.form.FieldSet',
		'Ext.layout.container.Fit',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'HDSM.EnumMetadata',
		'HDSM.component.form.TagField',
		'HDSM.i18n',
		'HDSM.view.anfrage.detail.AnfrageWizardDialogController',
		'HDSM.view.anfrage.detail.AnfrageWizardDialogViewModel'
	],

	uses: [
		'BC.i18n.Localizator',
		'HDSM.component.form.FileUploadField',
		'HDSM.component.form.HaendlerCombo',
		'HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel',
		'HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel',
		'HDSM.modelGen.anfrage.AnfrageInfoITOModel',
		'HDSM.view.anfrage.detail.AnfrageDetailTab'
	],

	controller: 'hdsmAnfrageWizardDialogController',
	viewModel: { type: 'hdsmAnfrageWizardDialogViewModel' },

	layout: 'fit',

	modal: true,
	modeHolder: true,
	bind: {
		mode: '{dialogMode}',
		title: '{title}'
	},

	config: {
		detailConfig: { xtype: 'hdsmAnfrageDetailTab' }
	},

	bbar: ['->',
		BC.component.Button.createButtonPrevious({
			handler: 'onPreviousStep',
			modeBehavior: null,
			hidden: true,
			bind: {
				hidden: '{activeTab === 0}'
			}
		}),
		BC.component.Button.createButtonNext({
			handler: 'onNextStep',
			modeBehavior: null,
			disabled: true,
			bind: {
				hidden: '{radioValue === "existing" || activeTab !== 0}',
				disabled: '{buttonDisabled}'
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			modeBehavior: null,
			formBind: true,
			disabled: true,
			hidden: true,
			bind: {
				hidden: '{radioValue === "new" && activeTab === 0}',
				disabled: '{!step1Valid}'
			}
		}),
		BC.component.Button.createButtonCancel({
			handler: 'onClose',
			modeBehavior: null
		})
	],

	items: [
		{
			xtype: 'bcSlaveTabPanel',
			preventHeader: true,
			width: 900,
			height: 600,
			bind: {
				activeTab: '{activeTab}',
				tabPermissions: '{wizardPermissions}'
			},
			tabItems: [
				{
					xtype: 'bcFormPanel',
					tabPermissionName: 'step1',
					bindToRecord: 'wizardData',
					markEditableFields: true,
					bodyPadding: 0,
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					listeners: {
						validitychange: 'onStep1ValidityChange'
					},
					items: [{
						xtype: 'fieldset',
						margin: 0,
						flex: 5,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						defaults: {
							disabled: true,
							allowBlank: false
						},
						items: [{
							xtype: 'bcRadioGroup',
							defaultBindProperty: null,
							usesPrimitiveValue: true,
							disabled: false,
							vertical: true,
							columns: 1,
							defaults: {
								defaultBindProperty: 'value',
								padding: 10
							},
							bind: {
								value: '{radioValue}'
							},
							listeners: {
								change: 'onRadioGroupChange'
							},
							items: [{
								boxLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.AnfrageWizardDialog.EXISTING_ANFRAGE_RADIO_TEXT||Bemerkung zu einer bereits bestehenden Anfrage erfassen##"),   //HDSM.i18n.text.EXISTING_ANFRAGE_RADIO_TEXT,
								inputValue: 'existing',
							}, {
								xtype: 'bcKeyValueCombo',
								metadata: HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.idAnfrage,
								emptyText: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.AnfrageWizardDialog.ANFRAGE_COMBO_EMPTY_TEXT||Bitte erfassen Sie Teile der Anfrage Nr. oder des Stichworts der Anfrage##"),
								defaultBindProperty: 'value',
								forceSelection: true,
								allowBlank: false,
								hideTrigger: true,
								queryParam: 'anfrageLike',
								margin: '0 0 0 25',
								minChars: 3,
								width: 300,
								listConfig: {
									minWidth: 200,
									emptyText: BC.i18n.text.common.msg.noMatchDataFound.TEXT
								},
								bind: {
									store: '{anfrageStore}',
									disabled: '{radioValue === "new"}',
									selection: '{selectedAnfrage}'
								},
								listeners: {
									change: 'onAnfrageChange'
								}
							}, {
								//boxLabel:HDSM.i18n.text.NEW_ANFRAGE_RADIO_TEXT,
								boxLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.AnfrageWizardDialog.NEW_ANFRAGE_RADIO_TEXT||Neue Anfrage anlegen und Bemerkung dazu erfassen##"),
								inputValue: 'new'
							}]
						}, {
							xtype: 'hdsmHaendlerCombo',
							fieldLabel: HDSM.i18n.text.HANDLER,
							emptyText: BC.i18n.text.common.msg.searchDealer.TEXT,
							metadata: HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.haendlerInfo,
							defaultBindProperty: 'selection',
							store: {
								//type: 'bcStore',
								url: 'haendler/readHaendlerRestrictCombo.json',
								//model: 'HDSM.modelGen.anfrage.HaendlerWithNameShortInfoOTOModel'
							},
							bind: {
								behavior: '{haendlerBehavior}'
							},
							listeners: {
								change: 'onDealerChange'
							}
						}, {
							xtype: 'bcKeyValueCombo',
							fieldLabel: HDSM.i18n.text.TYP,
							metadata: HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.anfrageTyp,
							defaultBindProperty: 'selection',
							editable: false,
							bind: {
								store: '{anfrageTypStore}',
								disabled: '{radioValue === "existing"}'
							},
							listeners: {
								change: 'onBereichAnfrageTypChange'
							}
						},
							// 	{
							// 	xtype: 'bcLocalizedEnumCombo',
							// 	fieldLabel:HDSM.i18n.text.anfrage.field.bereich.LABEL,
							// 	enumName:HDSM.EnumMetadata.anfrage.AnfrageAnlassBereich.systemName,
							// 	metadata:HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.bereich,
							// 	defaultBindProperty: 'selection',
							// 	editable: false,
							// 	bind: {
							// 		disabled: '{radioValue === "existing"}'
							// 	},
							// 	listeners: {
							// 		change: 'onBereichAnfrageTypChange'
							// 	}
							// },
							{
								xtype: 'bcKeyValueCombo',
								fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$Anlass##"),

								metadata: HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.anlass,
								defaultBindProperty: 'selection',
								queryCaching: false,
								editable: false,
								bind: {
									store: '{anlassStore}',
									disabled: '{anlassDisabled}'
								},
								listeners: {
									change: 'onAnlassChange'
								}
							}, {
								// 	xtype: 'bcTextField',
								// 	fieldLabel:BC.i18n.Localizator.createKey("HDSM.i18n", "$$Betreff##"),
								//
								// 	metadata:HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.stichwort,
								// 	bind: {
								// 		disabled: '{radioValue === "existing"}'
								// 	}
								// }, {
								xtype: 'bcComboBox',
								fieldLabel: BC.i18n.text.common.field.note.LABEL,
								name: 'tajtrlik',
								margin: '20 0 0 0',
								forceSelection: true,
								queryCaching: false,
								allowBlank: true,
								editable: false,
								bind: {
									store: '{bemerkungStore}',
									disabled: `{!wizardData.${HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.anlass.name}}`
								},
								listeners: {
									change: 'onBemerkungChange'
								}
							}, {
								xtype: 'bcTextArea',
								metadata: HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata.bemerkung,
								margin: '1 0 1 105',
								height: 220,
								bind: {
									disabled: `{!wizardData.${HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.anlass.name}}`
								}
							},
							{
								xtype: 'hdsmFileUploadField',
								fieldLabel: BC.i18n.text.common.field.document.LABEL,
								metadata: HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata.document,
								//reference: 'fileUpload',
								allowBlank: true,
								bind: {
									disabled: `{!wizardData.${HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.anlass.name}}`
								},
								listeners: {
									render: 'onFileUploadRender'
								}
							}
						]
					}, {
						xtype: 'fieldset',
						margin: 0,
						flex: 4,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						defaults: {
							disabled: true
						},
						items: [{
							xtype: 'bcKeyValueCombo',
							fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$grid.col.label|Sichtbar für##"),
							metadata: HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata.werKannSehen,
							autoLoadOnValue: true,
							allowBlank: false,
							editable: false,
							hidden: true,
							bind: {
								store: '{werKannSehenStore}',
								behavior: '{otherBehavior}'
							},
							listeners: {
								change: 'onWerKannSehenChange'
							}
						}, {
							xtype: 'bcRadioGroup',
							usesPrimitiveValue: true,
							vertical: true,
							columns: 1,
							defaults: {
								defaultBindProperty: null,
								padding: 10
							},
							metadata: HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata.recipientType,
							items: [{
								boxLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$form.field.label.bemerkungNurFuerMich||Keine Lesebestätigung anfordern##"),
								inputValue: HDSM.EnumMetadata.common.CommentRecipientType.constants.BEMERKUNG_NUR_FUER_MICH.name
							}, {
								boxLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$form.field.label.bemerkungFuerEmpfaenger||Lesebestätigung anfordern##"),
								inputValue: HDSM.EnumMetadata.common.CommentRecipientType.constants.BEMERKUNG_FUER_EMPFAENGER.name
							}],
							bind: {
								disabled: `{!wizardData.${HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.anlass.name}}`
							},
							listeners: {
								change: 'onRecipientTypeChange'
							}
						},
							{
								xtype: 'hdsmTagField',
								//flex: 0,
								width: 200,
								fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.AnfrageWizardDialog||Empfangerliste##"),
								name: HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata.empfaengerList.name,
								allowBlank: false,
								tagField: {
									queryMode: 'remote',
									queryCaching: false,
									bind: {
										store: '{empfaengerListStore}'
									}
								},
								bind: {
									behavior: '{empfaengerListBehavior}'
								}
							},
							// 	{
							// 	xtype: 'bcTextField',				//
							//  fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$form.field.label||Bearbeitungsvermerkt##"),
							//
							// 	metadata:HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.bearbeitungsvermerk,
							// 	margin: '20 0 0 0',
							// 	labelAlign: 'top',
							// 	hidden: true,
							// 	bind: {
							// 		behavior: '{otherBehavior}'
							// 	}
							// }
						]
					}]
				}
				, {
					xtype: 'bcFormPanel',
					tabPermissionName: 'step2',
					bindToRecord: 'wizardData',
					markEditableFields: true,
					bodyPadding: 0,
					layout: 'fit',
					listeners: {
						activate: 'onStatusInit',
						validitychange: 'onStep2ValidityChange'
					},
					items: [{
						xtype: 'fieldset',
						margin: 0,
						defaults: {
							xtype: 'bcKeyValueCombo',
							defaultBindProperty: 'selection',
							queryCaching: false,
							forceSelection: true,
							editable: false
						},
						items: [{
							fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$common.field.status.LABEL|Status##"),
							metadata: HDSM.modelGen.anfrage.AnfrageInfoITOModel.metadata.status,
							bind: {
								store: '{statusComboStore}',
								//permissionLevel: `{permissions.${ HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel.metadata.statusChangePermission.name}}`
							},
							listeners: {
								change: 'onStatusChange'
							}
						}, {
							fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$common.field.zustaendig.LABEL|Zuständig##"),
							metadata: HDSM.modelGen.anfrage.AnfrageInfoITOModel.metadata.zustaendig,
							bind: {
								store: '{zustaendigComboStore}',
								//permissionLevel: `{permissions.${ HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel.metadata.zustaendigChangePermission.name}}`
							}
						}, {
							fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$common.field.worker.LABEL|Bearbeiter##"), //BC.i18n.text.common.field.worker.LABEL,
							metadata: HDSM.modelGen.anfrage.AnfrageInfoITOModel.metadata.bearbeiter,
							bind: {
								store: '{bearbeiterComboStore}',
								//permissionLevel: `{permissions.${ HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel.metadata.bearbeiterVisibilityPermission.name}}`
							}

						}
							// , {
							// 	xtype: 'bcCheckBox',
							// 	boxLabel:HDSM.i18n.text.UMGESETZT_ERLEDIGT_CHECKBOX_TEXT1,
							// 	metadata:HDSM.modelGen.anfrage.AnfrageInfoITOModel.metadata.istAktuelleAbweichungenFreigegebenChecked,
							// 	defaultBindProperty: 'value',
							// 	bind: {
							// 		permissionLevel: `{permissions.${ HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel.metadata.istAnfrageKannAbweichungenAvailablePermission.name}}`
							// 	},
							// 	listeners: {
							// 		change: 'onAbweichungenChange'
							// 	}
							// }, {
							// 	xtype: 'component',
							// 	margin: '20 0 0 0',
							// 	html:HDSM.i18n.text.BESTANDSUMSETZUNG_UMGESETZT_ERLEDIGT_INFO,
							// 	hidden: true,
							// 	bind: {
							// 		permissionLevel: `{permissions.${ HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel.metadata.istAbweichungenDesVerkaufendenTextAvailablePermission.name}}`
							// 	}
							// }, {
							// 	xtype: 'hdsmAnfrageCarListContainer',
							// 	margin: '20 0 0 0',
							// 	bind: {
							// 		data: '{fahrzeuglisteErgebnisData}'
							// 	},
							// 	listeners: {
							// 		download: 'onCarListDownload'
							// 	}
							// }
						]
					}]
				}
			]
		}]
});