/**
 * TODO - add description
 *
 * @author simon.kohout
 * @since 18.05.2020
 */
Ext.define('SDBP.component.planning.monetary.plan.PromoteActionPlanDocumentContainer', {
	extend: 'Ext.Container',
	alias: 'widget.sdbpPromoteActionPlanDocumentContainer',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FileUploadField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'SDBP.i18n'
	],


	config: {

		fileUploadField: {
			xtype: 'bcFileUploadField',
			downloadAllowed: true,
			width: 420,
			flex: 1,
			emptyText: true,
			fileField: {
				emptyText: BC.i18n.text.common.msg.attachDocument.TEXT
			}
		},

		changeByUserNameField: {
			xtype: 'bcDisplayField',
			height: 22,
			labelWidth: 100,
			margin: '0 10 0 10',
			width: 250,
			fieldLabel: SDBP.i18n.text.HOCHGELADEN_VON,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
		},

		changeAtField: {
			xtype: 'bcDisplayField',
			/* height must be same as the hardcoded value in upload field... */
			height: 22,
			flex: 1,
			labelWidth: 30,
			fieldLabel: SDBP.i18n.text.AM,
			format: BC.utils.DateUtils.formats.DATE_TIME_WITHOUT_SECONDS,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
		}

	},


	layout: {
		type: 'hbox'
	},
	margin: '10 0 0 0',

	initComponent: function () {
		const me = this;
		me.items = [me.getFileUploadField(),
			{
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				flex: 1,
				itemId: 'documentInfo',
				margin: '0 0 0 5',
				hidden: true,
				items: [me.getChangeByUserNameField(), me.getChangeAtField()]
			}];
		me.callParent();
		const listeners = {
				click: function () {
					me.down('#documentInfo').setHidden(true);
				}
			};
		const fileUploadField = me.items.items[0];
		fileUploadField.getRemoveButton().on(listeners);
	},

	// applyFileUploadField: function (newFileUploadField, oldFileUploadField) {
	// 	const me = this,
	// 		listeners = {
	// 			click: function () {
	// 				me.down('#documentInfo').setHidden(true);
	// 			}
	// 		};
	//
	// 	if (!newFileUploadField.isComponent) {
	// 		newFileUploadField = Ext.widget(newFileUploadField);
	//
	// 	}
	//
	// 	if (oldFileUploadField) {
	// 		oldFileUploadField.getRemoveButton().un(listeners);
	// 	}
	//
	// 	newFileUploadField.getRemoveButton().on(listeners);
	// 	return newFileUploadField;
	// },



	applyChangeByUserNameField: function (newChangeByUserNameField, oldChangeByUserNameField) {
		const me = this,
			listeners = {
				change: function (cmp, value) {
					me.onChangeByUserNameChanged.apply(me, arguments);
				}
			};

		if (!newChangeByUserNameField.isComponent) {
			newChangeByUserNameField = Ext.widget(newChangeByUserNameField);
		}

		if (oldChangeByUserNameField) {
			oldChangeByUserNameField.un(listeners);
		}
		newChangeByUserNameField.on(listeners);
		return newChangeByUserNameField;
	},

	onChangeByUserNameChanged: function (cmp, value) {
		const documentInfoContainer = this.down('#documentInfo');
		if (this.isHidden()) {
			return;
		}
		documentInfoContainer.setHidden(!value);
	}

});
