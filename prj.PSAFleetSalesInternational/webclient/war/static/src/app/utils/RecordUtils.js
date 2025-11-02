/**
 * TODO - add description
 *
 * @author petr.darbujan
 * @since 14.06.2018
 */
Ext.define('PSAFS.utils.RecordUtils', {
	singleton: true,

	/**
	 * Iterate through all records and set required value to the record if the permission allows it
	 *
	 * @param {Ext.data.Model[]} records
	 * @param {String} fieldName name of the field
	 * @param {Object} value the value which has to be set to all records
	 * @param {String} [permissionFieldName] name of the attribute where permission for value is saved.
	 * @param {Boolean} [commitChanges] indicates whether permission evaluation is necessary
	 */
	setValueToRecords: function (records, fieldName, value, permissionFieldName, commitChanges) {
		var recordsLength = records.length,
		/** @type {Ext.data.Model} */
		record;

		for (var i = 0; i < recordsLength; i++) {
			record = records[i];

			if (permissionFieldName && record.get(permissionFieldName) !== BC.JsonEnum.permissionLevel.constants.ENABLED.name) {
				continue;
			}
			record.set(fieldName, value);
		}

		if (commitChanges === true) {
			record.commit(true, [fieldName]);
		}

	}
});