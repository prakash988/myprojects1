/**
 *  sdscTextArea with overriden with support of conversion between <br> tag and /n character
 *
 * @author adam.dressler
 * @since 13.12.2017
 */
Ext.define('SDSC.component.form.TextArea', {
	extend: 'BC.component.form.TextArea',
	alias: 'widget.sdscTextArea',

	setValue: function (value) {
		if (value){
			value = value.replace(/<br\s*[\/]?>/gi, "\n");
		}

		this.callParent([value]);
	},

	getValue: function () {
		var value = this.callParent(arguments);

		if (value) {
			value = value || '';
			value = value.replace(/(?:\r\n|\r|\n)/g, '<br/>');
		}

		return value
	}

});