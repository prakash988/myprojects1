/**
 * Extended model.
 *
 * @author jan.milota
 * @since 26.10.2016
 */
Ext.define('SDSC.model.community.forum.ForumTopicViewModel', {
	extend: 'SDSC.modelGen.community.forum.ForumTopicViewOTOModel',

	requires: [
		'BC.data.AjaxProxy',
		'BC.data.JsonWriter',
		'SDSC.model.community.forum.ForumCategoryInfoModel',
		'SDSC.model.community.forum.ForumInfoModel',
		'SDSC.modelGen.community.forum.ForumTopicViewOTOModel'
	],

	idProperty: SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.forumTopicId.name,

	hasOne: [{
		name: SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.forum.name,
		model: 'SDSC.model.community.forum.ForumInfoModel'
	}, {
		name: SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.forumCategory.name,
		model: 'SDSC.model.community.forum.ForumCategoryInfoModel'
	}],

	proxy: {
		type: 'bcAjaxProxy',
		writer: {
			type: 'bcJsonWriter',
			dataExtractors: {
				destroy: function (record) {
					return {
						forumTopicId: record.getId(),
						changeTimestamp: record.get(SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.changeTimestamp.name)
					};
				}
			}
		},
		api: {
			destroy: 'forum/deleteTopic.json'
		}
	}
});