package inpt.master.data.ai.modelregistry.service;

import java.util.List;

/** Options communes de pagination et de tri : page+limit ou offset+limit, et sort=champ,asc|desc (répétable). */
public record ListParams(Integer page, int limit, Integer offset, List<String> sort) {}
