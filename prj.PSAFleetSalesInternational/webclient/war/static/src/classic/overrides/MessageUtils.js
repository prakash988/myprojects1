/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 17.01.2018
 */
Ext.define('PSAFS.overrides.MessageUtils', {
	override: 'BC.utils.MessageUtils',

	requires: [
		'BC.i18n',
		'BC.utils.MessageUtils'
	],

	/**
	 * Shows a warning dialog "Please select item from the list/grid"
	 * Typical usage: user has to select item from a list/grid
	 * See documentation for "showMsgBox" function
	 */
	showNoRecordSelectedWarning: function (context) {
		this.showMsgBox(Ext.apply({
			title: BC.i18n.text.common.dlg.warning.TITLE,
			msg: BC.i18n.text.common.msg.selectSomeRecord.TEXT,
			type: BC.utils.MessageUtils.types.WARNING,
			context: context
		}));
	},

	showInfo:function (msg, context) {
		this.showMsgBox({
			title: BC.i18n.text.common.dlg.info.TITLE,
			msg: msg,
			type: BC.utils.MessageUtils.types.INFO,
			context: {mandantContext: context}
		});
	},

	showWarning:function (msg, context) {
		this.showMsgBox({
			title: BC.i18n.text.common.dlg.warning.TITLE,
			msg: msg,
			type: BC.utils.MessageUtils.types.WARNING,
			context: {mandantContext: context}
		});
	},

	/**
	 * Shows a warning dialog "Cannot submit - the form is invalid"
	 * Typical usage: on form submit - notification "form is invalid" to the user
	 * See documentation for "showMsgBox" function
	 */
	showFormIsInvalid: function (context) {
		this.showMsgBox(Ext.apply({
			title: BC.i18n.text.common.dlg.warning.TITLE,
			msg: BC.i18n.text.common.msg.clientInvalid.TEXT,
			type: BC.utils.MessageUtils.types.WARNING,
			context: context
		}));
	},

	/**
	 * Shows a warning dialog "Cannot submit - the form is invalid"
	 * Typical usage: on form submit - notification "form is invalid" to the user
	 * See documentation for "showMsgBox" function
	 */
	showSubTabIsInvalid: function (subTabTitle, context) {
		this.showMsgBox(Ext.apply({
			title: BC.i18n.text.common.dlg.warning.TITLE,
			msg: Ext.String.format(BC.i18n.text.common.msg.INVALIDDATAONSUBTAB, subTabTitle),
			type: BC.utils.MessageUtils.types.WARNING,
			context: context
		}));
	},


	/**
	 * Shows a warning dialog "Requested subTab is unavailable"
	 * Typical usage: a link form one subTab to other subTab that is "unavailable" (e.g. rules/permission)
	 * See documentation for "showMsgBox" function
	 * @param {String} subTabTitle - the title of subTab which is unavailable
	 */
	showSubTabIsUnavailable: function (subTabTitle, context) {
		this.showMsgBox(Ext.apply({
			title: BC.i18n.text.common.dlg.warning.TITLE,
			msg: Ext.String.format(BC.i18n.text.common.msg.SUBTABISUNAVAILABLE, subTabTitle),
			type: BC.utils.MessageUtils.types.WARNING,
			context: context
		}));
	},

	/**
	 * Shows a message dialog with server-side message
	 * Typical usage: failure callback for ajax requests
	 * @param result {Object} ajax request response object or form.action.request object; sample:
	 *        {	data: [],
	 *  		success: false,
	 *  		msg: "The event of this name already exists.",
	 *  		responseType: "ERROR",
	 *  		responseLogNumber: 2154875415
	 *  	}
	 * See documentation for "showMsgBox" function
	 */
	showRequestResult: function (result, context) {
		if (Ext.isObject(result)) {
			var msgObject = {};
			msgObject.type = result.responseType;
			msgObject.msg = result.msg;
			msgObject.logNumber = result.responseLogNumber;
			msgObject.context = context
		}

		this.showMsgBox(msgObject);
	},

	/**
	 * Shows a default deletion confirmation dialog
	 * @param {Function} callback
	 * @returns {BC.component.MessageBox}
	 */
	showDeleteConfirmation: function (callback, context) {
		return BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, callback, context);
	}
});