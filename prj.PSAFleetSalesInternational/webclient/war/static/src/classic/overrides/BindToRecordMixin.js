/**
 * Remove after the code will have been moved into lib.Sencha.bc.common
 *
 * @author petr.darbujan
 * @since 07.01.2022
 */
Ext.define('PSAFS.overrides.BindToRecordMixin', {
	override: 'BC.mixin.BindToRecordMixin',

	/**
	 *
	 * @param field
	 * @param bindToRecord
	 * @param propertyName
	 * @param fieldPropertyName
	 *
	 * @private
	 */
	createBindingDescriptor: function (field, bindToRecord, propertyName, fieldPropertyName) {
		var descriptor = '{' + (field.bindToRecord || this.bindToRecord),
			regExp = /^[A-Za-z_][A-Za-z0-9_]*([^,;-][A-Za-z0-9_]*)*$/;

		if (Ext.isString(propertyName)) {
			descriptor += '.' + propertyName;
		}

		if (Ext.isObject(propertyName[i]) && propertyName[i].hasOwnProperty('name')) {
			descriptor += '.' + propertyName[i].name;
		}

		if (Ext.isArray(propertyName)) {
			for (var name = '', i = 0, len = propertyName.length; i < len; i++) {
				if (Ext.isString(propertyName[i])) {
					descriptor += '.' + propertyName[i];
				}
				if (Ext.isObject(propertyName[i]) && propertyName[i].hasOwnProperty('name')) {
					descriptor += '.' + propertyName[i].name;
				}
			}
		}
		descriptor += '}';

		// field names should not contain any other characters as in regular expression above (e.g. '-' or '+' etc.)
		// otherwise there could be a problem with unexpected token then
		if (regExp.test(fieldPropertyName)) {
			var bind = {};

			if (field.getBind()) {
				bind[fieldPropertyName] = descriptor;
				field.setBind(bind);
			} else {
				// Field binding is not processed yet or there is no binding at all
				bind = field.getConfig('bind') || {};
				bind[fieldPropertyName] = descriptor;
				field.setConfig('bind', descriptor);
			}
			(fieldPropertyName === 'permissionLevel')
				? field.$permissionAutoBound = true
				: field.$formAutoBound = true;
		} else {
			Ext.log({
				level: 'warn',
				msg: 'The field name ' + fieldPropertyName + ' does not match regular expression ' + regExp.toString() + ' to work with bindToRecord "' + (field.bindToRecord || this.bindToRecord) + '". ' +
					'Please set the correct field name or in case you do not want this field to be automatically bound set its defaultBindProperty to null.'
			});
		}
	}
});