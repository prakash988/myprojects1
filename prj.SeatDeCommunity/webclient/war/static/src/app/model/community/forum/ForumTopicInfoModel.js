/**
 * Forum topic info model
 *
 * @author simon.kohout
 * @since 29.05.2017
 */
Ext.define('SDSC.model.community.forum.ForumTopicInfoModel', {
	extend: 'SDSC.modelGen.community.forum.ForumTopicInfoOTOModel',

	requires: [
		'Ext.util.Base64',
		'SDSC.modelGen.community.forum.ForumTopicInfoOTOModel'
	],


	toUrl: function () {
		return 'topic/' + Ext.util.Base64.encode(Ext.JSON.encode({ forumTopicId: this.getId() }));
	},

	idProperty: SDSC.modelGen.community.forum.ForumTopicInfoOTOModel.metadata.forumTopicId.name

});