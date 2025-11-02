/**
 * Mandant model.
 *
 * @author Sreeraj Rajappan
 * @since 18-07-2017
 */
Ext.define('HDSM.model.Mandant', {
	extend: 'Ext.data.Model',

	fields: [{
		type: 'int',
		name: 'index'
	}, {
		type: 'string',
		name: 'name'
	}]
});