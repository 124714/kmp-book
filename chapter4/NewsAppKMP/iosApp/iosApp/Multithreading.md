#### 4.37
```
func getNewsList()-> AnyPublisher<[NewsItem], Error> {
    return Deferred {
        Future { promise in
            self.getNewsList { response, error in
                if let data = response?.content?.articles {
                    promise(.success(data))
                    if let error = response?.errorResponse {
                        promise(.failure(CustomError(error: error.message)))
                    }
                    if let error = error {
                        promise(.failure(error))
                    }
                }
            }
        }.eraseToAnyPublisher()
    }
}
```


#### 4.55
```
    func loadNews() async-> Result<[NewsItem],Error> {
        return await withCheckedContinuation{ continuation in        newsService.getNewsList(completionHandler: {
            response, error in
            if let news = response?.content?.articles {                    continuation.resume(returning: .success(news))
            }
            if let error = response?.errorResponse {                    continuation.resume(returning:                              .failure(CustomError(error: error.message)))
            }
            if let error = error {                    continuation.resume(returning:                 .failure(CustomError(error: error.localizedDescription)))
            }
        })
        }
    }

```


#### 4.56
```
    func requestAsync<T>(wrapper: AnyFlow<T>) async -> Result<T?,Error>{
        return await withCheckedContinuation{
            continuation in
            wrapper.collect { result in
                continuation.resume(returning: .success(result))
            } onCompletion: { error in
                continuation.resume(returning:  .failure(CustomError(error: error)))
            }
        }
    }
```

