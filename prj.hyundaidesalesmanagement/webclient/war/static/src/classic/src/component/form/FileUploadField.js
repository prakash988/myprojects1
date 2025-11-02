/**
 * The upload field
 * It creates a field container with these fields [filefield, displayfield, removeButton]
 * It can upload file via Xhr request immediately (on file select) or not
 * value: KeyValueObject
 * The emptyText can be specified or used the predefined one
 *
 * Validation:
 *  It is invalid when file-upload is in progress
 *  It is invalid when server returns "success=false": show response.info.msg as field.error.msg
 *
 *  File type restriction:
 *   Use accept property of filefield {@link Ext.form.field.File#accept }
 *   @example
 *   {
		xtype: 'bcFileXhrUploadField',
		fieldLabel: 'Document - E (no mode behaviour, accept image)',
		name: 'documentE',
		fileField: {
			accept:'.docx,.txt,image/*'
		},
	},
 *    OR
 *    Use BC functionality acceptedFileTypes {@link #acceptedFileTypes}
 *
 * To disable instant upload (file upload on file change) set instantUpload to false. {@link #instantUpload}
 *
 * @see JSLIB-262
 * @see 2022-04-27 PDA JSLIB-327 E~1) The fileField can not be maneged by BehaviorMixin (It is managed by behavior its parent - FileUploadField
 * @see 2022-05-30 PDA JSLIB-327 E~2) When server returns error-msg the fileFiled is blocked by its loading mask
 * @see 2022-05-30 PDA JSLIB-327 I~1) Highlight the file upload with icon - "spinning cog"
 *
 * @example
 * {
			xtype: 'bcFormPanel',
			markEditableFields: true,
			bindToRecord: 'formData',
			scrollable: true,
			title: 'bcFileUploadField',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			width: 500,
			height: 200,
			buttons: [
				BC.component.Button.createButtonEdit({
					handler: 'onEdit',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
				}),

				BC.component.Button.createButtonCancel({
					handler: 'onEditCancel',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
				})
			],
			defaults: {
				labelWidth: 200
			},
			items: [
				{
					xtype: 'bcFileUploadField',
					fieldLabel: 'Document - A ',
					name: 'documentA',
					allowBlank: false,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
				},
				{
					xtype: 'bcFileUploadField',
					fieldLabel: 'Document - B (downloadAllowed)',
					name: 'documentB',
					downloadAllowed: true,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
					listeners: {
						download: 'onDocumentADownload'
					}
				},
				{
					xtype: 'displayfield',
					fieldLabel: 'Document A.id',
					name: 'documentA.id'

				},
				{
					xtype: 'displayfield',
					fieldLabel: 'Document A.name',
					name: 'documentA.text'
				}
			]
		},
 *
 * @author bretislav.kindl
 * @since 09.06.2020
 */
Ext.define('HDSM.component.form.FileUploadField', {
	extend: 'Ext.form.FieldContainer',
	alias: 'widget.hdsmFileUploadField',

	mixins: ['BC.mixin.FieldMetadataMixin'],

	requires: [
		'BC.component.form.DisplayField',
		'BC.i18n',
		'BC.utils.LinkUtils',
		'Ext.Button',
		'Ext.form.field.File',
		'Ext.layout.container.HBox'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RequestUtils'
	],

	cls: Ext.baseCSSPrefix + 'bc-file-upload-field',

	defaultBindProperty: 'value',
	isFormField: true,
	publishes: ['value'],
	twoWayBindable: ['value'],

	layout: {
		type: 'hbox'
	},

	/**
	 * @event download
	 * Fires whenever the user clicks on the file-name-link
	 * the file-name-link is shown if the property "downloadAllowed"=true and the file is already on the server (value.id is known)
	 * @param {BC.KeyValueOTO} value
	 */

	/**
	 * A text shown in field's tooltip when a file being uploaded
	 * This text will be used when {@link #isFileScannedOnServer = false}
	 * @property {String} uploadInProgressText
	 */
	uploadInProgressText: BC.i18n.Localizator.createKey("HDSM.i18n", "$$fileUploadField.msg.UPLOAD_IN_PROGRESS||File is being uploaded, please wait...##"),

	/**
	 * A text shown in field's tooltip when a file being uploaded and scanned on server
	 * This text will be used when {@link #isFileScannedOnServer = true}
	 * @property {String} uploadInProgressText
	 */
	uploadAndScanInProgressText: BC.i18n.Localizator.createKey("HDSM.i18n", "$$fileUploadField.msg.UPLOAD_AND_SCAN_IN_PROGRESS||Das von Ihnen hochgeladene Dokument wird gerade überprüft.<br/>Dies kann einige Zeit in Anspruch nehmen.<br/><STRONG>Bitte haben Sie einen Moment Geduld!</STRONG>##"),

	/**
	 * Defines which message will be shown when a file is being uploaded:
	 *  false .... {@link #uploadInProgressText}   //default
	 *  true  .... {@link #uploadInProgressText}
	 */
	isFileScannedOnServer: false,

	/**
	 * @private
	 */
	uploadingFile: false,

	serverErrorMsg: null,

	config: {

		allowBlank: true,
		/**
		 * @cfg {BC.KeyValueOTO|null} value
		 */
		value: null,
		/**
		 *  @cfg {String} uploadUrl - url where to upload a file
		 */
		uploadUrl: 'system/insertDocument.upmedia',

		/**
		 * This fileField configuration is designed only for fine-tuning of the fileField that will be created by this component
		 * Typically we want add the validation or style
		 * @cfg {Object} fileField
		 */
		fileField: {
			xtype: 'filefield',
			name: 'document',
			defaultBindProperty: null,
			clearOnSubmit: false,
			isModeAware: false,
			value: null,
			width: 24,
			flex: 1
		},

		/**
		 * @cfg {Object} displayField Configuration for the display field
		 */
		displayField: {
			xtype: 'bcDisplayField',
			defaultBindProperty: null,
			isModeAware: false,
			hidden: true,
			height: 22,
			flex: 1
		},
		/**
		 * @cfg {Object} removeButton Configuration for the button responsible for document removal
		 */
		removeButton: {
			xtype: 'button',
			iconCls: 'bc-button-detailGrid-remove-icon',
			isModeAware: false,
			formLine: true,
			hidden: true,
			width: 24
		},

		infoField: {
			xtype: 'box',
			cls: 'upload-info',
			hidden: true
		},

		/**
		 * File type restriction
		 * @cfg {String[]|null} list of file extensions that are allowed, if null no restrictions will be set
		 * @example
		 * ['txt','pdf','log']
		 */
		acceptedFileTypes: null,

		/**
		 * If the value.id is known and property "downloadAllowed" is true then
		 * The the file-name (display field) is a link-styled
		 * After the click on link the component fires "download" event
		 * @cfg {boolean} downloadAllowed
		 */
		downloadAllowed: false,

		/**
		 * Text that will be shown in display field, if value is empty.
		 * If true, default text in defaultEmptyText will be shown, if null or false, no text will be shown.
		 * @cfg {String|Boolean|null} emptyText
		 */
		emptyText: null,

		/**
		 * Setting for uploading instantly on file input or on form submit
		 * @cfg {Boolean}
		 */
		instantUpload: true
	},

	/**
	 * @private
	 * @link #emptyText
	 */
	defaultEmptyText: BC.i18n.text.common.msg.noAttachedDocument.TEXT,

	/**
	 * depends on mode behavior
	 * @private
	 */
	editable: true,

	/**
	 * Errors list
	 * @type {String[]}
	 * @private
	 */
	fieldErrors: [],

	/**
	 * Resets fieldErrors list
	 */
	resetFieldErrors() {
		this.fieldErrors = [];
	},

	/**
	 * Adds error to fieldErrors list
	 * @param {String}error
	 */
	setFieldError: function (error) {
		this.getFileField().setActiveError(error);
		this.fieldErrors.push(error);
	},

	/**
	 * Get list of errors from fieldError
	 * @returns {String[]}
	 */
	getFieldErrors: function () {
		return this.fieldErrors;
	},

	updateBehavior: function (behavior) {
		this.editable = BC.utils.BehaviorUtils.isEnabled(Ext.isObject(behavior) ? behavior.name : behavior);
		if (Ext.isDefined(this.getValue()) && this.getValue() !== null) {
			if (Ext.isDefined(this.getValue().id) && Ext.isDefined(this.getValue().text)) {
				this.toggleToView(true); // view
			}
		} else {
			this.toggleToView(!this.editable);
		}
		this.callParent(arguments);
	},

	initComponent: function () {
		this.items = [this.getFileField(), this.getDisplayField(), this.getRemoveButton(), this.getInfoField()];
		this.callParent(arguments);
		this.resetFieldErrors();
		this.validate();
	},

	/**
	 * @private
	 */
	applyValue: function (newValue) {
		if (!Ext.isEmpty(newValue)) {
			if (newValue.hasOwnProperty('id') && newValue.hasOwnProperty('text')) {
				if (!Ext.isEmpty(newValue.id) && !Ext.isEmpty(newValue.text)) {
					return newValue;
				}
			}
		}
		return null;
	},

	/**
	 * @param {BC.KeyValueOTO} value
	 */
	updateValue: function (value) {
		const me = this,
			doUpdate = function () {
				me.getDisplayField().setValue(value && value.text);
				me.toggleToView(!Ext.isEmpty(value) || (!Ext.isEmpty(value) === me.editable));
			};

		if (me.rendered) {
			doUpdate();
		} else {
			me.on({ afterrender: doUpdate, single: true });
		}
	},

	/**
	 * @protected
	 */
	applyFileField: function (newFileField, oldFileField) {
		let me = this,
			listeners = {
				change: function () {
					me.onFileFieldChange.apply(me, arguments);
				}
			};

		if (!Ext.isEmpty(me.getAcceptedFileTypes())) {
			let regex = new RegExp(".+\\.(" + this.getAcceptedFileTypes().join('|') + ")$", "i");
			Ext.define('Override.form.field.VTypes', {
				override: 'Ext.form.field.VTypes',

				requires: [
					'BC.i18n',
				],

				// vtype validation function
				fileType: function (value) {
					return this.fileTypeRe.test(value);
				},
				// RegExp for the value to be tested against within the validation function
				fileTypeRe: regex,
				// vtype Text property: The error text to display when the validation function
				// returns false
				fileTypeText: BC.i18n.Localizator.createKey("HDSM.i18n", "$$fileUploadField.msg.INVALID_FILE_TYPE||Unzulässiger Dateityp##"),


			});
			let acceptString = "." + me.getAcceptedFileTypes().join(",.")
			Ext.apply(newFileField, {
				vtype: "fileType",
				accept: acceptString
			});
		}

		if (!newFileField.isComponent) {
			newFileField = Ext.widget(newFileField);
			newFileField.on(listeners);
		}

		if (oldFileField) {
			oldFileField.un(listeners);
		}

		return newFileField;
	},

	/**
	 * @protected
	 */
	applyDisplayField: function (newDisplayField) {
		let me = this, renderer;
		if (!newDisplayField.isComponent) {
			newDisplayField = Ext.widget(newDisplayField);
		}
		renderer = function (fileName) {
			let output;
			if (Ext.isEmpty(me.getValue()) && me.getEmptyText() !== null && me.getEmptyText()) {
				output = Ext.isString(me.getEmptyText()) ? me.getEmptyText() : me.defaultEmptyText;
			} else {
				output = me.getDownloadAllowed() ?
					BC.utils.LinkUtils.generateLink(fileName, function () {
						let value = me.getValue();
						if (me.getDownloadAllowed() && value && value.id) {
							me.fireEvent('download', value);
						}
					}) : fileName
			}
			return output;
		}
		
		Ext.apply(newDisplayField, {
			renderer: renderer
		});

		return newDisplayField;
	},

	/**
	 * @protected
	 */
	applyRemoveButton: function (newRemoveButton, oldRemoveButton) {
		let me = this,
			listeners = {
				click: function () {
					me.btnRemoveClick.apply(me, arguments);
				}
			};

		if (!newRemoveButton.isComponent) {
			newRemoveButton = Ext.widget(newRemoveButton);
			newRemoveButton.on(listeners);
		}

		if (oldRemoveButton) {
			oldRemoveButton.un(listeners);
		}
		return newRemoveButton;
	},

	/**
	 * @protected
	 */
	applyInfoField: function (newField) {
		if (!newField.isComponent) {
			newField = Ext.widget(newField);
		}
		return newField;
	},

	/**
	 * @private
	 */
	getFileInFileField: function () {
		return this.getFileField().fileInputEl.dom.files[0];
	},

	/**
	 * @private
	 */
	onFileFieldChange: function (fileField, fileName) {
		let me = this,
			file = this.getFileInFileField();

		if (me.getInstantUpload() && !Ext.isEmpty(file)) {
			me.uploadingFile = true;

			fileField.disable(); // Choosing another file while uploading is not allowed
			me.validate();

			me.getInfoField().show();

			BC.utils.RequestUtils.uploadFile(file, 'document', me.getUploadUrl())
				.then(function (result) {
					me.uploadingFile = false;
					me.serverErrorMsg = null;
					fileField.setLoading(false);
					me.resetFieldErrors();
					if (!result.success && result.msg) {
						fileField.setActiveError(result.msg);
						me.setFieldError(result.msg);
					} else if (result.success) {
						let newValue = Ext.isObject(result.data) ?
							result.data : {
								id: result.data.id,
								text: fileName
							};
						me.setValue(newValue);
						me.publishState('value', newValue);
					}
					me.getInfoField().hide();
					me.validate();
				})
				.catch(function (result) {
					me.getInfoField().hide();
					me.resetFieldErrors();

					if (!result.success && result.msg) {
						fileField.setActiveError(result.msg);
						me.setFieldError(result.msg);
					}
					me.serverErrorMsg = result.msg;
					me.uploadingFile = false;
					fileField.enable();
					me.reset();
				})
				.done();
		} else if (Ext.isEmpty(file)) {
			me.reset();
		}
	},

	/**
	 *  @private
	 */
	btnRemoveClick: function () {
		this.reset();
		this.toggleToView(false);
	},

	/**
	 * Toggles the view [file upload field, label+ remove button]
	 * @private
	 * @param {boolean} isView 'true' = label and remove button are visible (file upload field is hidden)
	 */
	toggleToView: function (isView) {
		let fileField = this.getFileField();
		fileField.setHidden(isView);
		fileField.setDisabled(isView);
		this.getDisplayField().setHidden(!(isView));
		this.getRemoveButton().setHidden(!(isView && this.editable));
		if (isView) {
			this.serverErrorMsg = null;
			fileField.setRawValue('');
			this.resetFieldErrors();
		}
		this.validate();
	},

	/**
	 * @return {boolean} `true` if there is a file to be uploaded
	 */
	hasFileForUpload: function () {
		return this.getInstantUpload() ? false : !Ext.isEmpty(this.getFileInFileField());
	},

	/**
	 * @link Ext.form.field.Field#markInvalid
	 */
	markInvalid: function (errors) {
		this.getFileField().markInvalid(errors);
		this.publishState('valid', this.valid = false);
	},

	isFileUpload: function () {
		return false;
	},
	
	/**
	 * @param {boolean} newValue
	 */
	updateAllowBlank: function (newValue) {
		let me = this,
			behavior = this.behavior;
		if (!me.isConfiguring && me.rendered) {
			this.getFileField().removeCls('bc-mandatory-field');
			if (newValue !== undefined) {
				this.getFileField().allowBlank = newValue;
			}
			if (this.getFileField().allowBlank === false && this.hidden === false && this.disabled === false && this.readOnly !== true && (!this.behavior || (this.behavior && behavior.disabled === false && behavior.readOnly === false))) {
				me.labelSeparator = ":<span class='bc-allow-blank-false-mark'>*</span>";
				this.getFileField().addCls('bc-mandatory-field');
			} else {
				me.labelSeparator = ":"
			}
			me.setFieldLabel(me.getFieldLabel()); // Updates label with new labelSeparator
			me.validate();
		} else {
			if (newValue !== undefined) {
				if (me.getFileField() && me.getFileField().isInstance) {
					me.getFileField().allowBlank = newValue;
				} else {
					this.config.fileField.allowBlank = newValue;
				}
			}
		}
	},

	setReadOnly: function () {
		this.updateAllowBlank(); // Here we manage the red asterix in a field-label.
	},

	/**
	 * @private
	 */
	resetWithoutFileDelete: function () {
		let fileField = this.getFileField();
		this.resetFieldErrors();
		fileField.unsetActiveError();
		fileField.clearInvalid();
		this.getDisplayField().reset();
		this.setValue(null);
		this.validate();
	},
	
	/**
	 * @private
	 */
	reset: function () {
		let fileField = this.getFileField();
		this.serverErrorMsg = null;
		this.resetFieldErrors();
		fileField.unsetActiveError();
		fileField.clearInvalid();
		fileField.setRawValue("");
		fileField.reset();
		this.getDisplayField().reset();
		this.setValue(null);
		this.validate();
	},

	/**
	 * Distributes a validation request to both inner fields
	 * @link Ext.form.field.Field#isValid
	 * @returns {*|boolean}
	 */
	isValid: function () {
		let me = this,
			fileField = me.getFileField();

		if (me.isDisabled() || me.isHidden()) {
			return true;
		}

		fileField.validate();
		// If we are in configuration and not validating any values, skip out of here
		if (me.isConfiguring && me.validateOnInit === 'none') {
			return true;
		}

		if (!Ext.isEmpty(me.getValue()) || (!me.getInstantUpload() && !Ext.isEmpty(this.getFileInFileField()))) {
			return true;
		}

		// if field is disabled and cfg not set to validate if disabled, skip out of here
		if (me.uploadingFile) {
			return false;
		}
		if (!fileField.isHidden() & !Ext.isEmpty(fileField.getActiveErrors()) || !Ext.isEmpty(me.getFieldErrors())) {
			return false;
		}

		if (!fileField.allowBlank && !fileField.disabled && !fileField.hidden && Ext.isEmpty(this.getFileInFileField())) {
			return false;
		}
		return true;
	},

	getErrors: function () {
		const me = this,
			fileField = me.getFileField(),
			errors = [];

		if (me.uploadingFile) {
			errors.push((this.isFileScannedOnServer) ? this.uploadAndScanInProgressText : this.uploadInProgressText);
		}

		if (this.serverErrorMsg) {
			errors.push(this.serverErrorMsg);
		}

		if (!fileField.allowBlank && !fileField.disabled && !fileField.hidden && (!this.value || (this.value && !this.value.id))) {
			errors.push('Can not be empty.');
		}

		return errors;
	},

	/**
	 * Evaluates this "field's" dirtiness
	 * @return {boolean}
	 */
	isDirty: function () {
		return this.getFileField().isDirty();
	},

	/**
	 * Returns whether or not the field value is currently valid by {@link #getErrors validating}
	 * the field's current value, and fires the {@link #validitychange} event if the field's
	 * validity has changed since the last validation.
	 * **Note**: {@link #disabled} fields are always treated as valid.
	 *
	 * Custom implementations of this method are allowed to have side-effects such as triggering
	 * error message display. To validate without side-effects, use {@link #isValid}.
	 *
	 * @return {Boolean} True if the value is valid, else false
	 */
	validate: function () {
		this.markInvalid(this.getErrors());
		return this.checkValidityChange(this.isValid());
	},

	checkValidityChange: function (isValid) {
		let me = this;

		if (isValid !== me.wasValid) {
			me.wasValid = isValid;
			me.fireEvent('validitychange', me, isValid);
		}
		return isValid;
	}
});